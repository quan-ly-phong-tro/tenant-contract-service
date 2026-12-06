package vn.troviet.tenantcontractservice.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CreateContractRequest(
        @NotNull UUID roomId,
        @NotNull UUID tenantAccountId,
        @NotBlank @Size(max = 120) String tenantName,
        @NotNull LocalDate startsOn,
        @NotNull @PositiveOrZero @Digits(integer = 15, fraction = 0) BigDecimal deposit
) {
}
