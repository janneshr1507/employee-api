package com.jannesh.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LeaveApplicationDTO {
    private Long id;
    private Long empId;
    private int leaveCount;
    private String leaveReason;
    private String status;
    private String statusReason;
}
