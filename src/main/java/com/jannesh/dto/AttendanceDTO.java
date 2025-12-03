package com.jannesh.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter @Setter
public class AttendanceDTO {
    private Long id;
    private Long empId;
    private LocalDate date;
    private LocalTime clockIn;
    private LocalTime clockOut;
    private LocalTime workHours;
}
