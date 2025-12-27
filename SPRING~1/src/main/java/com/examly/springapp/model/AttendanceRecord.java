package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable=false)
    private Long employeeCode;

    @Column(nullable = false)
    private Date date;
    @Column(nullable = false)
    private String status;
    public AttendanceRecord() {
    }
    public AttendanceRecord(Long employeeCode, Date date, String status) {
        this.employeeCode = employeeCode;
        this.date = date;
        this.status = status;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Long getEmployeeCode() {
        return employeeCode;
    }
    public void setEmployeeCode(Long employeeCode) {
        this.employeeCode = employeeCode;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    
}
