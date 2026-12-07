package vn.troviet.tenantcontractservice.config;

import java.io.IOException;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import tools.jackson.databind.ObjectMapper;
import vn.troviet.tenantcontractservice.dto.response.ApiResponse;

@Configuration(proxyBeanMethods = false)
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, ObjectMapper mapper) {
        var roles = new JwtGrantedAuthoritiesConverter();
        roles.setAuthoritiesClaimName("role");
        roles.setAuthorityPrefix("ROLE_");
        var jwtConverter = new JwtAuthenticationConverter();
        jwtConverter.setJwtGrantedAuthoritiesConverter(roles);

        return http.csrf(AbstractHttpConfigurer::disable)
                .requestCache(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(access -> access
                        .requestMatchers("/actuator/health", "/v3/api-docs").permitAll()
                        .requestMatchers("/api/v1/tenant-profiles", "/api/v1/tenant-profiles/**").hasRole("LANDLORD")
                        .requestMatchers(HttpMethod.GET, "/api/v1/contracts", "/api/v1/contracts/**").hasAnyRole("LANDLORD", "TENANT")
                        .requestMatchers(HttpMethod.HEAD, "/api/v1/contracts", "/api/v1/contracts/**").hasAnyRole("LANDLORD", "TENANT")
                        .requestMatchers(HttpMethod.POST, "/api/v1/contracts").hasRole("LANDLORD")
                        .anyRequest().denyAll())
                .exceptionHandling(errors -> errors
                        .authenticationEntryPoint((request, response, error) -> unauthorized(response, mapper))
                        .accessDeniedHandler((request, response, error) ->
                                reject(response, mapper, 403, "FORBIDDEN", "Tài khoản không có quyền thực hiện yêu cầu.")))
                .oauth2ResourceServer(server -> server
                        .authenticationEntryPoint((request, response, error) -> unauthorized(response, mapper))
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtConverter)))
                .build();
    }

    private static void unauthorized(HttpServletResponse response, ObjectMapper mapper) throws IOException {
        response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
        reject(response, mapper, 401, "UNAUTHORIZED", "Cần token truy cập hợp lệ.");
    }

    private static void reject(HttpServletResponse response, ObjectMapper mapper, int status, String code, String message)
            throws IOException {
        response.setStatus(status);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getOutputStream().write(mapper.writeValueAsBytes(ApiResponse.failure(code, message)));
    }
}
