package com.onboarding.dto;

import com.onboarding.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

    private Long id;
    private ProfileDto profile;
    private List<WorkHistoryDto> workHistories;
    private Employee.OnboardingStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}