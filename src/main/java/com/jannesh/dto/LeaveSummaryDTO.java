package com.jannesh.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LeaveSummaryDTO {
    private Long id;
    private Long empId;
    private int totalLeaveCount;
    private int leavesConsumed;
    private int leaveBalance;
}
