package com.utec.gradecalculator.domain;

public class Teacher {
    public double requestFinalGrade(Student student, GradeCalculator calculator) {
        return calculator.calculateFinalGrade(student);
    }

    public void printStudentDetail(Student student, GradeCalculator calculator) {
        System.out.println("Estudiante: " + student.getName());
        System.out.println("Asistencia: " + student.getAttendance());
        System.out.println("Evaluaciones:");
        for (Evaluation eval : student.getEvaluations()) {
            System.out.println("  " + eval.getName() + ": Nota=" + eval.getGrade() + ", Peso=" + eval.getWeight());
        }
        System.out.println("Nota final: " + calculator.calculateFinalGrade(student));
    }
}
