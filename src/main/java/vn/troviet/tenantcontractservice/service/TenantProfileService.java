package vn.troviet.tenantcontractservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;
import vn.troviet.tenantcontractservice.client.AuthClient;
import vn.troviet.tenantcontractservice.dto.request.SaveTenantProfileRequest;
import vn.troviet.tenantcontractservice.dto.response.TenantProfileResponse;
import vn.troviet.tenantcontractservice.entity.TenantProfile;
import vn.troviet.tenantcontractservice.exception.InvalidTemporaryResidencePeriodException;
import vn.troviet.tenantcontractservice.exception.TenantProfileNotFoundException;
import vn.troviet.tenantcontractservice.mapper.TenantProfileMapper;
import vn.troviet.tenantcontractservice.repository.TenantProfileRepository;

@Service
public class TenantProfileService {

    private final TenantProfileRepository repository;
    private final TenantProfileMapper mapper;
    private final AuthClient authClient;
    private final TransactionTemplate transactions;

    public TenantProfileService(TenantProfileRepository repository, TenantProfileMapper mapper,
                                AuthClient authClient, TransactionTemplate transactions) {
        this.repository = repository;
        this.mapper = mapper;
        this.authClient = authClient;
        this.transactions = transactions;
    }

    @Transactional(readOnly = true)
    public List<TenantProfileResponse> findAll(UUID ownerAccountId) {
        return repository.findByOwnerAccountIdOrderByFullNameAscIdAsc(ownerAccountId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TenantProfileResponse findByTenantAccountId(UUID ownerAccountId, UUID tenantAccountId) {
        return mapper.toResponse(findProfile(ownerAccountId, tenantAccountId));
    }

    public TenantProfileResponse save(UUID ownerAccountId, UUID tenantAccountId, SaveTenantProfileRequest request) {
        var residence = request.temporaryResidence();
        if (residence != null && residence.endsOn() != null && residence.endsOn().isBefore(residence.startsOn())) {
            throw new InvalidTemporaryResidencePeriodException();
        }
        authClient.findTenant(tenantAccountId);
        return transactions.execute(status -> {
            repository.createIfAbsent(ownerAccountId, tenantAccountId, request.fullName());
            TenantProfile profile = findProfile(ownerAccountId, tenantAccountId);
            mapper.apply(profile, request);
            return mapper.toResponse(profile);
        });
    }

    private TenantProfile findProfile(UUID ownerAccountId, UUID tenantAccountId) {
        return repository.findByOwnerAccountIdAndTenantAccountId(ownerAccountId, tenantAccountId)
                .orElseThrow(TenantProfileNotFoundException::new);
    }
}
