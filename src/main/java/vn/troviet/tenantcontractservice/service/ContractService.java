package vn.troviet.tenantcontractservice.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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

    public ContractService(RentalContractRepository repository, ContractMapper mapper, RoomClient roomClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.roomClient = roomClient;
    }

    @Transactional(readOnly = true)
    public ContractResponse findById(UUID id) {
        return repository.findById(id).map(mapper::toResponse).orElseThrow(ContractNotFoundException::new);
    }

    public ContractResponse create(CreateContractRequest request) {
        roomClient.findById(request.roomId());
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }
}
