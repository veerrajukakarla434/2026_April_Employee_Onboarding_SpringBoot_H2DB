package com.onboarding.controller;

import com.onboarding.dto.ApiResponse;
import com.onboarding.dto.EmployeeRequest;
import com.onboarding.dto.EmployeeResponse;
import com.onboarding.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Employee Onboarding", description = "Employee onboarding management APIs")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    @Operation(summary = "Create new employee", description = "Creates a new employee with profile and work history")
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(
            @Valid @RequestBody EmployeeRequest request) {
        log.info("Received request to create employee");

        EmployeeResponse response = employeeService.createEmployee(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Employee created successfully", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID", description = "Retrieves employee details by ID")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(
            @PathVariable Long id) {
        log.info("Received request to get employee with ID: {}", id);

        EmployeeResponse response = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(ApiResponse.success("Employee retrieved successfully", response));
    }

    @GetMapping
    @Operation(summary = "Get all employees", description = "Retrieves all employees")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployees() {
        log.info("Received request to get all employees");

        List<EmployeeResponse> responses = employeeService.getAllEmployees();
        return ResponseEntity.ok(ApiResponse.success("Employees retrieved successfully", responses));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update employee", description = "Updates an existing employee")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {
        log.info("Received request to update employee with ID: {}", id);

        EmployeeResponse response = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(ApiResponse.success("Employee updated successfully", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete employee", description = "Deletes an employee by ID")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        log.info("Received request to delete employee with ID: {}", id);

        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted successfully", null));
    }

    @PostMapping("/{id}/submit")
    @Operation(summary = "Submit employee", description = "Submits employee for approval")
    public ResponseEntity<ApiResponse<EmployeeResponse>> submitEmployee(@PathVariable Long id) {
        log.info("Received request to submit employee with ID: {}", id);

        EmployeeResponse response = employeeService.submitEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee submitted successfully", response));
    }

    @PostMapping("/{id}/approve")
    @Operation(summary = "Approve employee", description = "Approves a submitted employee")
    public ResponseEntity<ApiResponse<EmployeeResponse>> approveEmployee(@PathVariable Long id) {
        log.info("Received request to approve employee with ID: {}", id);

        EmployeeResponse response = employeeService.approveEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee approved successfully", response));
    }

    @PostMapping("/{id}/reject")
    @Operation(summary = "Reject employee", description = "Rejects a submitted employee")
    public ResponseEntity<ApiResponse<EmployeeResponse>> rejectEmployee(@PathVariable Long id) {
        log.info("Received request to reject employee with ID: {}", id);

        EmployeeResponse response = employeeService.rejectEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee rejected successfully", response));
    }
}