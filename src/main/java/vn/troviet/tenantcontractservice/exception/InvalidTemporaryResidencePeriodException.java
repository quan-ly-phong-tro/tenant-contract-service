package vn.troviet.tenantcontractservice.exception;

import vn.troviet.tenantcontractservice.enums.ErrorCode;

public final class InvalidTemporaryResidencePeriodException extends BusinessException {

    public InvalidTemporaryResidencePeriodException() {
        super(ErrorCode.INVALID_TEMPORARY_RESIDENCE_PERIOD);
    }
}
