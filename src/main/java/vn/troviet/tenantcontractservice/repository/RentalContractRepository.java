package vn.troviet.tenantcontractservice.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.troviet.tenantcontractservice.entity.RentalContract;

public interface RentalContractRepository extends JpaRepository<RentalContract, UUID> {

    List<RentalContract> findByOwnerAccountIdOrderByStartsOnDescIdAsc(UUID ownerAccountId);

    List<RentalContract> findByTenantAccountIdOrderByStartsOnDescIdAsc(UUID tenantAccountId);

    Optional<RentalContract> findByIdAndOwnerAccountId(UUID id, UUID ownerAccountId);

    Optional<RentalContract> findByIdAndTenantAccountId(UUID id, UUID tenantAccountId);
}
