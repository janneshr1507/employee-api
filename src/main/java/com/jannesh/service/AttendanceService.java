package com.jannesh.service;

import com.jannesh.dto.AttendanceDTO;
import com.jannesh.entity.Attendance;
import com.jannesh.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final ModelMapper modelMapper;

    public AttendanceDTO markLogin(Long empId) {
        LocalDate currentDate = LocalDate.now();
        Attendance attendance = this.getTodayAttendance(empId);
        if(attendance != null) {
            throw new RuntimeException("Unable to login because only once in a day can employee clock-in");
        }
        Attendance createAttendance = new Attendance();
        createAttendance.setEmpId(empId);
        createAttendance.setDate(currentDate);
        createAttendance.setClockIn(LocalTime.now());

        return modelMapper.map(attendanceRepo.save(createAttendance), AttendanceDTO.class);
    }

    public AttendanceDTO markLogout(Long empId) {
        Attendance attendance = this.getTodayAttendance(empId);
        if(attendance == null) {
            throw new RuntimeException("Unable to logout, first need to login then only able to logout");
        }
        if(attendance.getClockOut() != null) {
            throw new RuntimeException("Already logged out in the day, cannot perform this operation again");
        }
        attendance.setClockOut(LocalTime.now());
        attendanceRepo.save(attendance);
        return modelMapper.map(this.calculateWorkHours(empId, LocalDate.now()), AttendanceDTO.class);
    }

    public Attendance calculateWorkHours(Long empId, LocalDate date) {
        Attendance attendance = attendanceRepo.findByEmpIdAndDate(empId, date);
        if(attendance == null || attendance.getClockIn() == null || attendance.getClockOut() == null) {
            throw new RuntimeException("Unable to calculate work hours, since login and logout both are required for calculation");
        }
        Duration duration = Duration.between(attendance.getClockIn(), attendance.getClockOut());
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;

        LocalTime workHours = LocalTime.of((int) hours, (int) minutes);
        attendance.setWorkHours(workHours);
        return attendanceRepo.save(attendance);
    }

    public Attendance getTodayAttendance(Long empId) {
        return attendanceRepo.findByEmpIdAndDate(empId, LocalDate.now());
    }

}
