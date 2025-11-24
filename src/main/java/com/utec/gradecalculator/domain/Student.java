package com.utec.gradecalculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String id;
    private String name;
    private int attendance;
    private List<Evaluation> evaluations;

    public Student(String id, String name, int attendance) {
        this.id = id;
        this.name = name;
        this.attendance = attendance;
        this.evaluations = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAttendance() { return attendance; }
    public List<Evaluation> getEvaluations() { return evaluations; }

    public void addEvaluation(Evaluation eval) {
        if (evaluations.size() < 10) {
            evaluations.add(eval);
        }
    }
}
