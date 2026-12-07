package vn.troviet.tenantcontractservice.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record TenantProfileResponse(
        UUID id, UUID tenantAccountId, String fullName, String phone, String cccd,
        TemporaryResidence temporaryResidence
) {
    public record TemporaryResidence(String address, LocalDate startsOn, LocalDate endsOn) {
    }
}
