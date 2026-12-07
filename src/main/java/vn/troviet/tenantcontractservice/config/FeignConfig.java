package vn.troviet.tenantcontractservice.config;

import feign.RequestInterceptor;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import vn.troviet.tenantcontractservice.enums.ErrorCode;
import vn.troviet.tenantcontractservice.exception.UpstreamServiceException;

@Configuration(proxyBeanMethods = false)
public class FeignConfig {

    private static final String REQUEST_ID_HEADER = "X-Request-Id";

    @Bean
    RequestInterceptor requestContextInterceptor() {
        return template -> {
            if (SecurityContextHolder.getContext().getAuthentication() instanceof JwtAuthenticationToken authentication) {
                template.header(HttpHeaders.AUTHORIZATION, "Bearer " + authentication.getToken().getTokenValue());
            }
            if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes) {
                String requestId = attributes.getRequest().getHeader(REQUEST_ID_HEADER);
                if (requestId != null && !requestId.isBlank()) {
                    template.header(REQUEST_ID_HEADER, requestId);
                }
            }
        };
    }

    @Bean
    ErrorDecoder upstreamErrorDecoder() {
        return (methodKey, response) -> new UpstreamServiceException(
                switch (response.status()) {
                    case 400 -> ErrorCode.INVALID_REQUEST;
                    case 404 -> ErrorCode.REFERENCE_NOT_FOUND;
                    case 409 -> ErrorCode.TENANT_EMAIL_ALREADY_EXISTS;
                    default -> ErrorCode.UPSTREAM_UNAVAILABLE;
                }
        );
    }
}
