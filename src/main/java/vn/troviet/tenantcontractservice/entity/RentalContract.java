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

    public RentalContract(UUID roomId, String tenantName, LocalDate startsOn, BigDecimal deposit) {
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

    public BigDecimal getDeposit() {
        return deposit;
    }
}
