package vn.troviet.tenantcontractservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTenantProfileRequest(
        @NotNull @Valid TenantAccount account,
        @NotNull @Valid SaveTenantProfileRequest profile
) {
    public record TenantAccount(
            @NotBlank @Email @Size(max = 254) String email,
            @NotBlank @Size(min = 12, max = 72) String password,
            @Size(max = 32) String phone
    ) {
        @Override
        public String toString() {
            return "TenantAccount[password=REDACTED]";
        }
    }
}
