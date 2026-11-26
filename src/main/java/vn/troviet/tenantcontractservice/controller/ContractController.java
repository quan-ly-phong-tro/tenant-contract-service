package vn.troviet.tenantcontractservice.controller;

import java.net.URI;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.troviet.tenantcontractservice.dto.request.CreateContractRequest;
import vn.troviet.tenantcontractservice.dto.response.ApiResponse;
import vn.troviet.tenantcontractservice.dto.response.ContractResponse;
import vn.troviet.tenantcontractservice.service.ContractService;

@RestController
@RequestMapping("/api/v1/contracts")
public class ContractController {

    private final ContractService service;

    public ContractController(ContractService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ApiResponse<ContractResponse> findById(@PathVariable UUID id) {
        return ApiResponse.success(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ContractResponse>> create(@Valid @RequestBody CreateContractRequest request) {
        ContractResponse contract = service.create(request);
        return ResponseEntity.created(URI.create("/api/v1/contracts/" + contract.id())).body(ApiResponse.success(contract));
    }
}
