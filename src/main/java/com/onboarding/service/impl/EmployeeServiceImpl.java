package com.onboarding.service.impl;

import com.onboarding.dto.EmployeeRequest;
import com.onboarding.dto.EmployeeResponse;
import com.onboarding.dto.WorkHistoryDto;
import com.onboarding.entity.Employee;
import com.onboarding.entity.WorkHistory;
import com.onboarding.exception.ResourceNotFoundException;
import com.onboarding.repository.EmployeeRepository;
import com.onboarding.service.EmployeeService;
import com.onboarding.util.EntityDtoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EntityDtoMapper mapper;

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        log.info("Creating new employee with email: {}", request.getProfile().getEmail());

        // Check if email already exists
        if (employeeRepository.existsByEmail(request.getProfile().getEmail())) {
            throw new IllegalArgumentException("Employee with email " +
                    request.getProfile().getEmail() + " already exists");
        }

        // Convert DTO to Entity
        Employee employee = mapper.toEmployee(request.getProfile());

        // Add work histories
        if (request.getWorkHistories() != null && !request.getWorkHistories().isEmpty()) {
            List<WorkHistory> workHistories = mapper.toWorkHistoryList(request.getWorkHistories());
            workHistories.forEach(employee::addWorkHistory);
        }

        // Save employee
        Employee savedEmployee = employeeRepository.save(employee);
        log.info("Employee created successfully with ID: {}", savedEmployee.getId());

        return mapper.toEmployeeResponse(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        log.info("Fetching employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        return mapper.toEmployeeResponse(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        log.info("Fetching all employees");

        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(mapper::toEmployeeResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        log.info("Updating employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        // Check if email is being changed and if new email already exists
        if (!employee.getEmail().equals(request.getProfile().getEmail()) &&
                employeeRepository.existsByEmail(request.getProfile().getEmail())) {
            throw new IllegalArgumentException("Employee with email " +
                    request.getProfile().getEmail() + " already exists");
        }

        // Update profile
        mapper.updateEmployeeFromProfileDto(employee, request.getProfile());

        // Update work histories
        employee.getWorkHistories().clear();
        if (request.getWorkHistories() != null && !request.getWorkHistories().isEmpty()) {
            List<WorkHistory> workHistories = mapper.toWorkHistoryList(request.getWorkHistories());
            workHistories.forEach(employee::addWorkHistory);
        }

        Employee updatedEmployee = employeeRepository.save(employee);
        log.info("Employee updated successfully with ID: {}", updatedEmployee.getId());

        return mapper.toEmployeeResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        log.info("Deleting employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        employeeRepository.delete(employee);
        log.info("Employee deleted successfully with ID: {}", id);
    }

    @Override
    public EmployeeResponse submitEmployee(Long id) {
        log.info("Submitting employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        if (employee.getStatus() != Employee.OnboardingStatus.DRAFT) {
            throw new IllegalArgumentException(
                    "Only employees in DRAFT status can be submitted");
        }

        employee.setStatus(Employee.OnboardingStatus.SUBMITTED);
        Employee submittedEmployee = employeeRepository.save(employee);
        log.info("Employee submitted successfully with ID: {}", submittedEmployee.getId());

        return mapper.toEmployeeResponse(submittedEmployee);
    }

    @Override
    public EmployeeResponse approveEmployee(Long id) {
        log.info("Approving employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        if (employee.getStatus() != Employee.OnboardingStatus.SUBMITTED) {
            throw new IllegalArgumentException(
                    "Only submitted employees can be approved");
        }

        employee.setStatus(Employee.OnboardingStatus.APPROVED);
        Employee approvedEmployee = employeeRepository.save(employee);
        log.info("Employee approved successfully with ID: {}", approvedEmployee.getId());

        return mapper.toEmployeeResponse(approvedEmployee);
    }

    @Override
    public EmployeeResponse rejectEmployee(Long id) {
        log.info("Rejecting employee with ID: {}", id);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        if (employee.getStatus() != Employee.OnboardingStatus.SUBMITTED) {
            throw new IllegalArgumentException(
                    "Only submitted employees can be rejected");
        }

        employee.setStatus(Employee.OnboardingStatus.REJECTED);
        Employee rejectedEmployee = employeeRepository.save(employee);
        log.info("Employee rejected successfully with ID: {}", rejectedEmployee.getId());

        return mapper.toEmployeeResponse(rejectedEmployee);
    }
}