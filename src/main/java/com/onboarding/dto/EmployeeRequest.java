package com.onboarding.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

    @NotNull(message = "Profile information is required")
    @Valid
    private ProfileDto profile;

    @Valid
    private List<WorkHistoryDto> workHistories = new ArrayList<>();
}