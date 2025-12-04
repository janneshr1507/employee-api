package com.jannesh.controller;

import com.jannesh.dto.AttendanceDTO;
import com.jannesh.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/mark-login/{empId}")
    public AttendanceDTO markLogin(@PathVariable("empId") Long empId) {
        return attendanceService.markLogin(empId);
    }

    @GetMapping("/mark-logout/{empId}")
    public AttendanceDTO markLogout(@PathVariable("empId") Long empId) {
        return attendanceService.markLogout(empId);
    }

    @GetMapping("/get-today-attendance/{empId}")
    public AttendanceDTO getTodayAttendance(@PathVariable("empId") Long empId) {
        return attendanceService.getTodayAttendance(empId);
    }
}
