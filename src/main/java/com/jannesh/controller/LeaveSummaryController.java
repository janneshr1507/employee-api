package com.jannesh.controller;

import com.jannesh.dto.LeaveSummaryDTO;
import com.jannesh.service.LeaveSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
public class LeaveSummaryController {
    private final LeaveSummaryService leaveSummaryService;

    @GetMapping("/get-leave-summary/{empId}")
    public LeaveSummaryDTO getLeaveSummary(@PathVariable("empId") Long empId) {
        return leaveSummaryService.getLeaveSummary(empId);
    }
}
