package com.utec.gradecalculator.presentation;

import com.utec.gradecalculator.application.*;
import com.utec.gradecalculator.domain.*;

public class GradeCalculatorController {
    private TeacherService teacherService;
    private GradeCalculatorService calculatorService;

    public GradeCalculatorController(TeacherService teacherService, GradeCalculatorService calculatorService) {
        this.teacherService = teacherService;
        this.calculatorService = calculatorService;
    }

    public void showStudentGrade(Student student) {
        double finalGrade = calculatorService.calculateFinalGrade(student);
        System.out.println("Nota final: " + finalGrade);
        teacherService.printStudentDetail(student, finalGrade);
    }
}
