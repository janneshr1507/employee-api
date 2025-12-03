package com.jannesh.repository;

import com.jannesh.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Attendance findByEmpIdAndDate(Long empId, LocalDate date);

    List<Attendance> findByEmpIdAndMonth(Long empId, Month month);
}
