package vn.troviet.tenantcontractservice.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rental_contracts")
public class RentalContract {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "owner_account_id", nullable = false, updatable = false)
    private UUID ownerAccountId;

    @Column(name = "tenant_account_id", nullable = false, updatable = false)
    private UUID tenantAccountId;

    @Column(name = "monthly_rent", nullable = false, precision = 15, scale = 0)
    private BigDecimal monthlyRent;

    @Column(name = "electricity_unit_price", nullable = false, precision = 15, scale = 0)
    private BigDecimal electricityUnitPrice;

    @Column(name = "water_unit_price", nullable = false, precision = 15, scale = 0)
    private BigDecimal waterUnitPrice;

    @Column(name = "room_id", nullable = false)
    private UUID roomId;

    @Column(name = "tenant_name", nullable = false, length = 120)
    private String tenantName;

    @Column(name = "starts_on", nullable = false)
    private LocalDate startsOn;

    @Column(nullable = false, precision = 15, scale = 0)
    private BigDecimal deposit;

    protected RentalContract() {
    }

    public RentalContract(UUID roomId, UUID ownerAccountId, UUID tenantAccountId, String tenantName,
                          LocalDate startsOn, BigDecimal deposit, BigDecimal monthlyRent,
                          BigDecimal electricityUnitPrice, BigDecimal waterUnitPrice) {
        this.ownerAccountId = ownerAccountId;
        this.tenantAccountId = tenantAccountId;
        this.monthlyRent = monthlyRent;
        this.electricityUnitPrice = electricityUnitPrice;
        this.waterUnitPrice = waterUnitPrice;
        this.roomId = roomId;
        this.tenantName = tenantName;
        this.startsOn = startsOn;
        this.deposit = deposit;
    }

    public UUID getId() {
        return id;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public String getTenantName() {
        return tenantName;
    }

    public LocalDate getStartsOn() {
        return startsOn;
    }

    public UUID getTenantAccountId() {
        return tenantAccountId;
    }

    public BigDecimal getMonthlyRent() {
        return monthlyRent;
    }

    public BigDecimal getElectricityUnitPrice() {
        return electricityUnitPrice;
    }

    public BigDecimal getWaterUnitPrice() {
        return waterUnitPrice;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }
}
