package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.AttendanceLog;

public interface AttendanceLogService {

    AttendanceLog addAttendanceLog(AttendanceLog attendanceLog);

    AttendanceLog updateAttendanceLog(Long id, AttendanceLog attendanceLog);

    List<AttendanceLog> getAllAttendanceLogs();
}
