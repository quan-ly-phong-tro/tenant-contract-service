package vn.troviet.tenantcontractservice.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.troviet.tenantcontractservice.entity.TenantProfile;

public interface TenantProfileRepository extends JpaRepository<TenantProfile, UUID> {

    List<TenantProfile> findByOwnerAccountIdOrderByFullNameAscIdAsc(UUID ownerAccountId);

    Optional<TenantProfile> findByOwnerAccountIdAndTenantAccountId(UUID ownerAccountId, UUID tenantAccountId);

    @Modifying
    @Query(value = """
            INSERT INTO tenant_profiles (owner_account_id, tenant_account_id, full_name)
            VALUES (:ownerAccountId, :tenantAccountId, :fullName)
            ON CONFLICT (owner_account_id, tenant_account_id) DO NOTHING
            """, nativeQuery = true)
    void createIfAbsent(@Param("ownerAccountId") UUID ownerAccountId,
                        @Param("tenantAccountId") UUID tenantAccountId,
                        @Param("fullName") String fullName);
}
