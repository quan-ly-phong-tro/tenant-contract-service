package vn.troviet.tenantcontractservice.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;
import vn.troviet.tenantcontractservice.dto.request.CreateContractRequest;
import vn.troviet.tenantcontractservice.dto.response.ContractResponse;
import vn.troviet.tenantcontractservice.dto.response.RoomReferenceResponse;
import vn.troviet.tenantcontractservice.entity.RentalContract;

@Component
public class ContractMapper {

    public RentalContract toEntity(CreateContractRequest request, UUID ownerAccountId, RoomReferenceResponse room) {
        return new RentalContract(request.roomId(), ownerAccountId, request.tenantAccountId(), request.tenantName(),
                request.startsOn(), request.deposit(), room.monthlyRent(), room.electricityUnitPrice(), room.waterUnitPrice());
    }

    public ContractResponse toResponse(RentalContract contract) {
        return new ContractResponse(contract.getId(), contract.getRoomId(), contract.getTenantName(),
                contract.getStartsOn(), contract.getDeposit(), contract.getTenantAccountId(), contract.getMonthlyRent(),
                contract.getElectricityUnitPrice(), contract.getWaterUnitPrice());
    }
}
