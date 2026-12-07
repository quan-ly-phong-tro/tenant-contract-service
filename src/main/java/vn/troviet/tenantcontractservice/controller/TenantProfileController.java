package vn.troviet.tenantcontractservice.controller;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.troviet.tenantcontractservice.dto.request.SaveTenantProfileRequest;
import vn.troviet.tenantcontractservice.dto.response.ApiResponse;
import vn.troviet.tenantcontractservice.dto.response.TenantProfileResponse;
import vn.troviet.tenantcontractservice.service.TenantProfileService;

@RestController
@RequestMapping("/api/v1/tenant-profiles")
public class TenantProfileController {

    private final TenantProfileService service;

    public TenantProfileController(TenantProfileService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TenantProfileResponse>>> findAll(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(ApiResponse.success(service.findAll(UUID.fromString(jwt.getSubject()))));
    }

    @GetMapping("/{tenantAccountId}")
    public ResponseEntity<ApiResponse<TenantProfileResponse>> findByTenantAccountId(
            @PathVariable UUID tenantAccountId, @AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(ApiResponse.success(service.findByTenantAccountId(UUID.fromString(jwt.getSubject()), tenantAccountId)));
    }

    @PutMapping("/{tenantAccountId}")
    public ResponseEntity<ApiResponse<TenantProfileResponse>> save(
            @PathVariable UUID tenantAccountId, @Valid @RequestBody SaveTenantProfileRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(ApiResponse.success(service.save(UUID.fromString(jwt.getSubject()), tenantAccountId, request)));
    }
}
