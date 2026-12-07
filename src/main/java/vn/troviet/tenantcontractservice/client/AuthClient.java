package vn.troviet.tenantcontractservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import vn.troviet.tenantcontractservice.dto.request.CreateTenantProfileRequest;
import vn.troviet.tenantcontractservice.dto.response.ApiResponse;
import vn.troviet.tenantcontractservice.dto.response.TenantAccountResponse;

@FeignClient(name = "auth-service")
public interface AuthClient {

    @GetMapping("/internal/tenant-accounts/{id}")
    ApiResponse<TenantAccountResponse> findTenant(@PathVariable("id") UUID id);

    @PostMapping("/internal/tenant-accounts")
    ApiResponse<TenantAccountResponse> createTenant(@RequestBody CreateTenantProfileRequest.TenantAccount request);
}
