package vn.troviet.tenantcontractservice.enums;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    CONTRACT_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy hợp đồng."),
    TENANT_PROFILE_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy hồ sơ người thuê."),
    INVALID_TEMPORARY_RESIDENCE_PERIOD(HttpStatus.BAD_REQUEST, "Ngày kết thúc tạm trú phải từ ngày bắt đầu trở đi."),
    REFERENCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy dữ liệu tham chiếu."),
    UPSTREAM_UNAVAILABLE(HttpStatus.BAD_GATEWAY, "Không thể lấy dữ liệu từ service liên quan."),
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "Dữ liệu yêu cầu không hợp lệ."),
    REQUEST_REJECTED(HttpStatus.BAD_REQUEST, "Yêu cầu không thể được xử lý."),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Đã xảy ra lỗi hệ thống.");

    private final HttpStatus status;
    private final String message;

    ErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public HttpStatus status() {
        return status;
    }

    public String message() {
        return message;
    }
}
