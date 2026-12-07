package vn.troviet.tenantcontractservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;
import vn.troviet.tenantcontractservice.client.AuthClient;
import vn.troviet.tenantcontractservice.dto.request.CreateTenantProfileRequest;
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

    public TenantProfileResponse create(UUID ownerAccountId, CreateTenantProfileRequest request) {
        validateResidence(request.profile());
        UUID tenantAccountId = authClient.createTenant(request.account()).data().id();
        return saveProfile(ownerAccountId, tenantAccountId, request.profile(), true);
    }

    public TenantProfileResponse save(UUID ownerAccountId, UUID tenantAccountId, SaveTenantProfileRequest request) {
        validateResidence(request);
        authClient.findTenant(tenantAccountId);
        return saveProfile(ownerAccountId, tenantAccountId, request, false);
    }

    private TenantProfileResponse saveProfile(UUID ownerAccountId, UUID tenantAccountId,
                                              SaveTenantProfileRequest request, boolean preserveExisting) {
        return transactions.execute(status -> {
            repository.createIfAbsent(ownerAccountId, tenantAccountId, request.fullName());
            var profile = repository.findForUpdate(ownerAccountId, tenantAccountId)
                    .orElseThrow(TenantProfileNotFoundException::new);
            if (!preserveExisting || profile.getPhone() == null) {
                mapper.apply(profile, request);
            }
            return mapper.toResponse(profile);
        });
    }

    private void validateResidence(SaveTenantProfileRequest request) {
        var residence = request.temporaryResidence();
        if (residence != null && residence.endsOn() != null && residence.endsOn().isBefore(residence.startsOn())) {
            throw new InvalidTemporaryResidencePeriodException();
        }
    }

    private TenantProfile findProfile(UUID ownerAccountId, UUID tenantAccountId) {
        return repository.findByOwnerAccountIdAndTenantAccountId(ownerAccountId, tenantAccountId)
                .orElseThrow(TenantProfileNotFoundException::new);
    }
}
