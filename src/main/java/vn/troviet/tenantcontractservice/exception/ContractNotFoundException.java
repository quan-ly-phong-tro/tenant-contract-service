package vn.troviet.tenantcontractservice.exception;

import vn.troviet.tenantcontractservice.enums.ErrorCode;

public final class ContractNotFoundException extends BusinessException {

    public ContractNotFoundException() {
        super(ErrorCode.CONTRACT_NOT_FOUND);
    }
}
