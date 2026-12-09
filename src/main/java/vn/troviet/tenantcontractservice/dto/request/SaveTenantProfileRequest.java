package vn.troviet.tenantcontractservice.dto.request;

import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SaveTenantProfileRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotBlank @Pattern(regexp = "[+]?[0-9]{9,15}") String phone,
        @Pattern(regexp = "[0-9]{12}") String cccd,
        @Valid TemporaryResidence temporaryResidence
) {
    public SaveTenantProfileRequest {
        if (cccd != null && cccd.isBlank()) {
            cccd = null;
        }
    }

    public record TemporaryResidence(
            @NotBlank @Size(max = 255) String address,
            @NotNull LocalDate startsOn,
            LocalDate endsOn
    ) {
    }
}
