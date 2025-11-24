package com.utec.gradecalculator.domain;

public class Main {
    public static void main(String[] args) {
        AttendancePolicy attendancePolicy = new AttendancePolicy(70); // 70% mínimo
        ExtraPointPolicyByYear extraPolicyByYear = new ExtraPointPolicyByYear();
        int academicYear = 2025;
        extraPolicyByYear.setYearPolicy(academicYear, true, 2.0); // Docentes acuerdan 2 puntos extra

        GradeCalculator calculator = new GradeCalculator(attendancePolicy, extraPolicyByYear, academicYear);
        Teacher teacher = new Teacher();

        Student student = new Student("001", "Juan Perez", 75);
        student.addEvaluation(new Evaluation("Parcial 1", 15, 0.2));
        student.addEvaluation(new Evaluation("Parcial 2", 18, 0.3));
        student.addEvaluation(new Evaluation("Proyecto", 17, 0.5));

        double finalGrade = teacher.requestFinalGrade(student, calculator);
        System.out.println("Nota final calculada: " + finalGrade);
        teacher.printStudentDetail(student, calculator);
    }
}
