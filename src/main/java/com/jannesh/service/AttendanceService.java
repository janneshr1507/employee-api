package com.jannesh.service;

import com.jannesh.dto.AttendanceDTO;
import com.jannesh.entity.Attendance;
import com.jannesh.repository.AttendanceRepository;
import com.jannesh.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final EmployeeRepository employeeRepo;
    private final AttendanceRepository attendanceRepo;
    private final ModelMapper modelMapper;

    public AttendanceDTO markLogin(Long empId) {

        if(!employeeRepo.existsById(empId))
            throw new EntityNotFoundException("Employee with the empId does not exists");
        if(attendanceRepo.existsByEmpIdAndDate(empId, LocalDate.now()))
            throw new RuntimeException("Already logged in, cannot login again");

        Attendance attendance = new Attendance();
        attendance.setEmpId(empId);
        attendance.setDate(LocalDate.now());
        attendance.setLastClockIn(LocalTime.now());
        return modelMapper.map(attendanceRepo.save(attendance), AttendanceDTO.class);
    }

    public AttendanceDTO markLogout(Long empId) {

        if(!employeeRepo.existsById(empId))
            throw new EntityNotFoundException("Employee with the empId does not exists");

        Attendance attendance = attendanceRepo.findByEmpIdAndDate(empId, LocalDate.now())
                .orElseThrow(() -> new RuntimeException("Without login you cannot logout"));

        if(attendance.getLastClockOut() != null) throw new RuntimeException("Already logged out, cannot perform logout again");
        attendance.setLastClockOut(LocalTime.now());

        Duration duration = Duration.between(attendance.getLastClockIn(), attendance.getLastClockOut());
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        LocalTime workHours = LocalTime.of((int) hours, (int) minutes, (int) seconds);
        attendance.setWorkHours(workHours);
        return modelMapper.map(attendanceRepo.save(attendance), AttendanceDTO.class);
    }

    public AttendanceDTO getTodayAttendance(Long empId) {
        Attendance attendance = attendanceRepo.findByEmpIdAndDate(empId, LocalDate.now())
                .orElseThrow(() -> new EntityNotFoundException("No activity found for the day of that employee"));
        return modelMapper.map(attendance, AttendanceDTO.class);
    }

}
