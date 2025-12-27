package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService service;

    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
        return service.createSummary(summary);
    }

    @GetMapping("/employee/code/{code}")
    public Page<DailyAttendanceSummary> getSummaryByEmployeeCode(
            @PathVariable String code,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam int page,
            @RequestParam int size) {

        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        return service.getByEmployeeCode(code, start, end, PageRequest.of(page, size));
    }

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getSummaryByEmployeeId(
            @PathVariable Long id,
            @RequestParam int page,
            @RequestParam int size) {

        Pageable pageable = PageRequest.of(page, size);
        return Page.empty(pageable);
    }
}
