package com.onboarding.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phone;

    private LocalDate dateOfBirth;

    @Column(length = 500)
    private String address;

    private String city;

    private String state;

    private String zipCode;

    private String country;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String position;

    private LocalDate joiningDate;

    @Enumerated(EnumType.STRING)
    private OnboardingStatus status;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkHistory> workHistories = new ArrayList<>();

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum OnboardingStatus {
        DRAFT,
        SUBMITTED,
        APPROVED,
        REJECTED
    }

    // Helper method to add work history
    public void addWorkHistory(WorkHistory workHistory) {
        workHistories.add(workHistory);
        workHistory.setEmployee(this);
    }

    // Helper method to remove work history
    public void removeWorkHistory(WorkHistory workHistory) {
        workHistories.remove(workHistory);
        workHistory.setEmployee(null);
    }
}