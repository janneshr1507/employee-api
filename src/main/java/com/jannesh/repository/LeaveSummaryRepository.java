package com.jannesh.repository;

import com.jannesh.entity.LeaveSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LeaveSummaryRepository extends JpaRepository<LeaveSummary, Long> {
    Optional<LeaveSummary> findByEmpId(Long empId);

    void deleteByEmpId(Long empId);
}
