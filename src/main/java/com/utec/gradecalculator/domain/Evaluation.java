package com.utec.gradecalculator.domain;

public class Evaluation {
    private String name;
    private double grade;
    private double weight;

    public Evaluation(String name, double grade, double weight) {
        this.name = name;
        this.grade = grade;
        this.weight = weight;
    }

    public String getName() { return name; }
    public double getGrade() { return grade; }
    public double getWeight() { return weight; }
}
