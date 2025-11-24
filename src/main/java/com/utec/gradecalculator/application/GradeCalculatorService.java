package com.utec.gradecalculator.application;

import com.utec.gradecalculator.domain.AttendancePolicy;
import com.utec.gradecalculator.domain.Evaluation;
import com.utec.gradecalculator.domain.ExtraPointPolicyByYear;
import com.utec.gradecalculator.domain.Student;

public class GradeCalculatorService {
    private AttendancePolicy attendancePolicy;
    private ExtraPointPolicyByYear extraPolicyByYear;
    private int academicYear;

    public GradeCalculatorService(AttendancePolicy attendancePolicy, ExtraPointPolicyByYear extraPolicyByYear, int academicYear) {
        this.attendancePolicy = attendancePolicy;
        this.extraPolicyByYear = extraPolicyByYear;
        this.academicYear = academicYear;
    }

    public double calculateFinalGrade(Student student) {
        if (!attendancePolicy.isAttendanceMet(student.getAttendance())) {
            return 0.0;
        }
        double finalGrade = 0.0;
        for (Evaluation eval : student.getEvaluations()) {
            finalGrade += eval.getGrade() * eval.getWeight();
        }
        if (extraPolicyByYear.isExtraAllowed(academicYear)) {
            finalGrade += extraPolicyByYear.getExtraPoints(academicYear);
        }
        return finalGrade;
    }
}
