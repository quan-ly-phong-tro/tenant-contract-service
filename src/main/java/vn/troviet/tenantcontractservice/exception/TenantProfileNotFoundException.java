package vn.troviet.tenantcontractservice.exception;

import vn.troviet.tenantcontractservice.enums.ErrorCode;

public final class TenantProfileNotFoundException extends BusinessException {

    public TenantProfileNotFoundException() {
        super(ErrorCode.TENANT_PROFILE_NOT_FOUND);
    }
}
