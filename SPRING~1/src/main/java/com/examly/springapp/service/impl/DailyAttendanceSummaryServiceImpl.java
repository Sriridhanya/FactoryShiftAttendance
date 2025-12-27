package com.examly.springapp.service.impl;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    @Override
    public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    @Override
    public Page<DailyAttendanceSummary> getByEmployeeCode(String code, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return repository.findByEmployeeCodeAndDateBetween(code, startDate, endDate, pageable);
    }
}