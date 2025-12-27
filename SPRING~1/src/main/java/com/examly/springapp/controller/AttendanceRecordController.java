package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.service.AttendanceRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/attendance-records")
public class AttendanceRecordController {

    private final AttendanceRecordService attendanceRecordService;

    @Autowired
    public AttendanceRecordController(AttendanceRecordService attendanceRecordService) {
        this.attendanceRecordService = attendanceRecordService;
    }

    @PostMapping
    public ResponseEntity<AttendanceRecord> createRecord(@RequestBody AttendanceRecord record) {
        AttendanceRecord createdRecord = attendanceRecordService.createAttendanceRecord(record);
        return new ResponseEntity<>(createdRecord, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AttendanceRecord>> getAllRecords() {
        List<AttendanceRecord> records = attendanceRecordService.getAllAttendanceRecords();
        return new ResponseEntity<>(records, HttpStatus.OK);
    }
}
