package com.utec.gradecalculator.domain;

public class AttendancePolicy {
    private int minAttendance;

    public AttendancePolicy(int minAttendance) {
        this.minAttendance = minAttendance;
    }

    public boolean isAttendanceMet(int attendance) {
        return attendance >= minAttendance;
    }
}
