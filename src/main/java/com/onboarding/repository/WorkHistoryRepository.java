package com.onboarding.repository;

import com.onboarding.entity.WorkHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkHistoryRepository extends JpaRepository<WorkHistory, Long> {

    List<WorkHistory> findByEmployeeId(Long employeeId);
}