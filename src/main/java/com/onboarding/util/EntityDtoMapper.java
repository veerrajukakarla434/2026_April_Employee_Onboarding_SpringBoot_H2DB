package com.onboarding.util;

import com.onboarding.dto.*;
import com.onboarding.entity.Employee;
import com.onboarding.entity.WorkHistory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EntityDtoMapper {

    // Convert Employee Entity to EmployeeResponse DTO
    public EmployeeResponse toEmployeeResponse(Employee employee) {
        if (employee == null) {
            return null;
        }

        EmployeeResponse response = new EmployeeResponse();
        response.setId(employee.getId());
        response.setProfile(toProfileDto(employee));
        response.setWorkHistories(toWorkHistoryDtoList(employee.getWorkHistories()));
        response.setStatus(employee.getStatus());
        response.setCreatedAt(employee.getCreatedAt());
        response.setUpdatedAt(employee.getUpdatedAt());

        return response;
    }

    // Convert ProfileDto to Employee Entity (partial)
    public Employee toEmployee(ProfileDto profileDto) {
        if (profileDto == null) {
            return null;
        }

        Employee employee = new Employee();
        employee.setFirstName(profileDto.getFirstName());
        employee.setLastName(profileDto.getLastName());
        employee.setEmail(profileDto.getEmail());
        employee.setPhone(profileDto.getPhone());
        employee.setDateOfBirth(profileDto.getDateOfBirth());
        employee.setAddress(profileDto.getAddress());
        employee.setCity(profileDto.getCity());
        employee.setState(profileDto.getState());
        employee.setZipCode(profileDto.getZipCode());
        employee.setCountry(profileDto.getCountry());
        employee.setDepartment(profileDto.getDepartment());
        employee.setPosition(profileDto.getPosition());
        employee.setJoiningDate(profileDto.getJoiningDate());
        employee.setStatus(Employee.OnboardingStatus.DRAFT);

        return employee;
    }

    // Convert Employee Entity to ProfileDto
    public ProfileDto toProfileDto(Employee employee) {
        if (employee == null) {
            return null;
        }

        ProfileDto profileDto = new ProfileDto();
        profileDto.setFirstName(employee.getFirstName());
        profileDto.setLastName(employee.getLastName());
        profileDto.setEmail(employee.getEmail());
        profileDto.setPhone(employee.getPhone());
        profileDto.setDateOfBirth(employee.getDateOfBirth());
        profileDto.setAddress(employee.getAddress());
        profileDto.setCity(employee.getCity());
        profileDto.setState(employee.getState());
        profileDto.setZipCode(employee.getZipCode());
        profileDto.setCountry(employee.getCountry());
        profileDto.setDepartment(employee.getDepartment());
        profileDto.setPosition(employee.getPosition());
        profileDto.setJoiningDate(employee.getJoiningDate());

        return profileDto;
    }

    // Convert WorkHistoryDto to WorkHistory Entity
    public WorkHistory toWorkHistory(WorkHistoryDto dto) {
        if (dto == null) {
            return null;
        }

        WorkHistory workHistory = new WorkHistory();
        workHistory.setId(dto.getId());
        workHistory.setCompanyName(dto.getCompanyName());
        workHistory.setJobTitle(dto.getJobTitle());
        workHistory.setStartDate(dto.getStartDate());
        workHistory.setEndDate(dto.getEndDate());
        workHistory.setDescription(dto.getDescription());
        workHistory.setLocation(dto.getLocation());

        return workHistory;
    }

    // Convert WorkHistory Entity to WorkHistoryDto
    public WorkHistoryDto toWorkHistoryDto(WorkHistory workHistory) {
        if (workHistory == null) {
            return null;
        }

        WorkHistoryDto dto = new WorkHistoryDto();
        dto.setId(workHistory.getId());
        dto.setCompanyName(workHistory.getCompanyName());
        dto.setJobTitle(workHistory.getJobTitle());
        dto.setStartDate(workHistory.getStartDate());
        dto.setEndDate(workHistory.getEndDate());
        dto.setDescription(workHistory.getDescription());
        dto.setLocation(workHistory.getLocation());

        return dto;
    }

    // Convert List of WorkHistory entities to List of WorkHistoryDto
    public List<WorkHistoryDto> toWorkHistoryDtoList(List<WorkHistory> workHistories) {
        if (workHistories == null) {
            return List.of();
        }

        return workHistories.stream()
                .map(this::toWorkHistoryDto)
                .collect(Collectors.toList());
    }

    // Convert List of WorkHistoryDto to List of WorkHistory entities
    public List<WorkHistory> toWorkHistoryList(List<WorkHistoryDto> dtos) {
        if (dtos == null) {
            return List.of();
        }

        return dtos.stream()
                .map(this::toWorkHistory)
                .collect(Collectors.toList());
    }

    // Update Employee entity from ProfileDto
    public void updateEmployeeFromProfileDto(Employee employee, ProfileDto profileDto) {
        if (employee == null || profileDto == null) {
            return;
        }

        employee.setFirstName(profileDto.getFirstName());
        employee.setLastName(profileDto.getLastName());
        employee.setEmail(profileDto.getEmail());
        employee.setPhone(profileDto.getPhone());
        employee.setDateOfBirth(profileDto.getDateOfBirth());
        employee.setAddress(profileDto.getAddress());
        employee.setCity(profileDto.getCity());
        employee.setState(profileDto.getState());
        employee.setZipCode(profileDto.getZipCode());
        employee.setCountry(profileDto.getCountry());
        employee.setDepartment(profileDto.getDepartment());
        employee.setPosition(profileDto.getPosition());
        employee.setJoiningDate(profileDto.getJoiningDate());
    }
}