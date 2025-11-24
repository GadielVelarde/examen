package com.utec.gradecalculator.domain;

public class ExtraPointPolicy {
    private double extraPoints;

    public ExtraPointPolicy(double extraPoints) {
        this.extraPoints = extraPoints;
    }

    public double applyExtraPoints(double grade) {
        return grade + extraPoints;
    }
}
