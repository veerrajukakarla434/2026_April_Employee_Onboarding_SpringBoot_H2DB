package com.onboarding.service;

import com.onboarding.dto.EmployeeRequest;
import com.onboarding.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long id);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    void deleteEmployee(Long id);

    EmployeeResponse submitEmployee(Long id);

    EmployeeResponse approveEmployee(Long id);

    EmployeeResponse rejectEmployee(Long id);
}