package vn.troviet.tenantcontractservice.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record RoomReferenceResponse(
        UUID id, BigDecimal monthlyRent, BigDecimal electricityUnitPrice, BigDecimal waterUnitPrice
) {
}
