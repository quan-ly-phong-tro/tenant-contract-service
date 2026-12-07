package vn.troviet.tenantcontractservice.mapper;

import org.springframework.stereotype.Component;
import vn.troviet.tenantcontractservice.dto.request.SaveTenantProfileRequest;
import vn.troviet.tenantcontractservice.dto.response.TenantProfileResponse;
import vn.troviet.tenantcontractservice.entity.TenantProfile;

@Component
public class TenantProfileMapper {

    public void apply(TenantProfile profile, SaveTenantProfileRequest request) {
        var residence = request.temporaryResidence();
        if (residence == null) {
            profile.update(request.fullName(), request.phone(), request.cccd(), null, null, null);
            return;
        }
        profile.update(request.fullName(), request.phone(), request.cccd(),
                residence.address(), residence.startsOn(), residence.endsOn());
    }

    public TenantProfileResponse toResponse(TenantProfile profile) {
        var residence = profile.getTemporaryResidenceAddress() == null ? null
                : new TenantProfileResponse.TemporaryResidence(profile.getTemporaryResidenceAddress(),
                        profile.getTemporaryResidenceStartsOn(), profile.getTemporaryResidenceEndsOn());
        return new TenantProfileResponse(profile.getId(), profile.getTenantAccountId(),
                profile.getFullName(), profile.getPhone(), profile.getCccd(), residence);
    }
}
