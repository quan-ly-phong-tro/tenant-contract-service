package vn.troviet.tenantcontractservice.exception;

import vn.troviet.tenantcontractservice.enums.ErrorCode;

public final class UpstreamServiceException extends BusinessException {

    public UpstreamServiceException(ErrorCode errorCode) {
        super(errorCode);
    }
}
