package vn.troviet.tenantcontractservice.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tenant_profiles")
public class TenantProfile {

    @Id
    private UUID id;

    @Column(name = "owner_account_id", nullable = false, updatable = false)
    private UUID ownerAccountId;

    @Column(name = "tenant_account_id", nullable = false, updatable = false)
    private UUID tenantAccountId;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(length = 16)
    private String phone;

    @Column(length = 12)
    private String cccd;

    @Column(name = "temporary_residence_address", length = 255)
    private String temporaryResidenceAddress;

    @Column(name = "temporary_residence_starts_on")
    private LocalDate temporaryResidenceStartsOn;

    @Column(name = "temporary_residence_ends_on")
    private LocalDate temporaryResidenceEndsOn;

    protected TenantProfile() {
    }

    public void update(String fullName, String phone, String cccd, String address, LocalDate startsOn, LocalDate endsOn) {
        this.fullName = fullName;
        this.phone = phone;
        this.cccd = cccd;
        this.temporaryResidenceAddress = address;
        this.temporaryResidenceStartsOn = startsOn;
        this.temporaryResidenceEndsOn = endsOn;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTenantAccountId() {
        return tenantAccountId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getCccd() {
        return cccd;
    }

    public String getTemporaryResidenceAddress() {
        return temporaryResidenceAddress;
    }

    public LocalDate getTemporaryResidenceStartsOn() {
        return temporaryResidenceStartsOn;
    }

    public LocalDate getTemporaryResidenceEndsOn() {
        return temporaryResidenceEndsOn;
    }
}
