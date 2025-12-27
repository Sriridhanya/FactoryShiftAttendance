package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    private final AttendanceLogService attendanceLogService;

    public AttendanceLogController(AttendanceLogService attendanceLogService) {
        this.attendanceLogService = attendanceLogService;
    }

    @PostMapping
    public ResponseEntity<AttendanceLog> addAttendanceLog(
            @RequestBody AttendanceLog attendanceLog) {

        AttendanceLog saved = attendanceLogService.addAttendanceLog(attendanceLog);
        return new ResponseEntity<>(saved, HttpStatus.CREATED); 
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> updateAttendanceLog(
            @PathVariable Long id,
            @RequestBody AttendanceLog attendanceLog) {

        AttendanceLog updated = attendanceLogService.updateAttendanceLog(id, attendanceLog);
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public ResponseEntity<List<AttendanceLog>> getAllAttendanceLogs() {
        return ResponseEntity.ok(attendanceLogService.getAllAttendanceLogs());
    }
}
