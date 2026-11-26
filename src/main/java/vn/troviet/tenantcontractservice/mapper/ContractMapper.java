package vn.troviet.tenantcontractservice.mapper;

import org.springframework.stereotype.Component;
import vn.troviet.tenantcontractservice.dto.request.CreateContractRequest;
import vn.troviet.tenantcontractservice.dto.response.ContractResponse;
import vn.troviet.tenantcontractservice.entity.RentalContract;

@Component
public class ContractMapper {

    public RentalContract toEntity(CreateContractRequest request) {
        return new RentalContract(request.roomId(), request.tenantName(), request.startsOn(), request.deposit());
    }

    public ContractResponse toResponse(RentalContract contract) {
        return new ContractResponse(contract.getId(), contract.getRoomId(), contract.getTenantName(),
                contract.getStartsOn(), contract.getDeposit());
    }
}
