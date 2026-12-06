package vn.troviet.tenantcontractservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.troviet.tenantcontractservice.client.AuthClient;
import vn.troviet.tenantcontractservice.client.RoomClient;
import vn.troviet.tenantcontractservice.dto.request.CreateContractRequest;
import vn.troviet.tenantcontractservice.dto.response.ContractResponse;
import vn.troviet.tenantcontractservice.exception.ContractNotFoundException;
import vn.troviet.tenantcontractservice.mapper.ContractMapper;
import vn.troviet.tenantcontractservice.repository.RentalContractRepository;

@Service
public class ContractService {

    private final RentalContractRepository repository;
    private final ContractMapper mapper;
    private final RoomClient roomClient;
    private final AuthClient authClient;

    public ContractService(RentalContractRepository repository, ContractMapper mapper, RoomClient roomClient, AuthClient authClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.roomClient = roomClient;
        this.authClient = authClient;
    }

    @Transactional(readOnly = true)
    public List<ContractResponse> findAll(UUID accountId, boolean landlord) {
        var contracts = landlord ? repository.findByOwnerAccountIdOrderByStartsOnDescIdAsc(accountId)
                : repository.findByTenantAccountIdOrderByStartsOnDescIdAsc(accountId);
        return contracts.stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ContractResponse findById(UUID id, UUID accountId, boolean landlord) {
        var contract = landlord ? repository.findByIdAndOwnerAccountId(id, accountId)
                : repository.findByIdAndTenantAccountId(id, accountId);
        return contract.map(mapper::toResponse).orElseThrow(ContractNotFoundException::new);
    }

    public ContractResponse create(CreateContractRequest request, UUID ownerAccountId) {
        var room = roomClient.findById(request.roomId()).data();
        authClient.findTenant(request.tenantAccountId());
        return mapper.toResponse(repository.save(mapper.toEntity(request, ownerAccountId, room)));
    }
}
