package vn.troviet.tenantcontractservice.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.troviet.tenantcontractservice.entity.RentalContract;

public interface RentalContractRepository extends JpaRepository<RentalContract, UUID> {
}
