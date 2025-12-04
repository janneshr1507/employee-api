package com.jannesh.repository;

import com.jannesh.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByEmpIdAndDate(Long empId, LocalDate date);
    boolean existsByEmpIdAndDate(Long empId, LocalDate date);
}
