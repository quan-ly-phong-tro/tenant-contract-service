package vn.troviet.tenantcontractservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record ContractResponse(
        UUID id, UUID roomId, String tenantName, LocalDate startsOn, BigDecimal deposit,
        UUID tenantAccountId, BigDecimal monthlyRent, BigDecimal electricityUnitPrice, BigDecimal waterUnitPrice
) {
}
