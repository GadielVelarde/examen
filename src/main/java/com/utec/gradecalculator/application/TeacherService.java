package com.utec.gradecalculator.application;

import com.utec.gradecalculator.domain.GradeCalculator;
import com.utec.gradecalculator.domain.Student;

public class TeacherService {
    public double requestFinalGrade(Student student, GradeCalculator calculator) {
        return calculator.calculateFinalGrade(student);
    }

    public void printStudentDetail(Student student, double finalGrade) {
        System.out.println("Estudiante: " + student.getName());
        System.out.println("Asistencia: " + student.getAttendance());
        System.out.println("Evaluaciones:");
        for (com.utec.gradecalculator.domain.Evaluation eval : student.getEvaluations()) {
            System.out.println("  " + eval.getName() + ": Nota=" + eval.getGrade() + ", Peso=" + eval.getWeight());
        }
        System.out.println("Nota final: " + finalGrade);
    }
}
