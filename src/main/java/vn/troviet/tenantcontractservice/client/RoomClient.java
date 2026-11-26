package vn.troviet.tenantcontractservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import vn.troviet.tenantcontractservice.dto.response.ApiResponse;
import vn.troviet.tenantcontractservice.dto.response.RoomReferenceResponse;

@FeignClient(name = "room-service")
public interface RoomClient {

    @GetMapping("/api/v1/rooms/{id}")
    ApiResponse<RoomReferenceResponse> findById(@PathVariable("id") UUID id);
}
