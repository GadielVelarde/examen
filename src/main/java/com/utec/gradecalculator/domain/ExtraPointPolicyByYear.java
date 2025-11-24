package com.utec.gradecalculator.domain;

import java.util.HashMap;
import java.util.Map;

public class ExtraPointPolicyByYear {
    private Map<Integer, Boolean> allYearsTeachers;
    private Map<Integer, Double> extraPointsByYear;

    public ExtraPointPolicyByYear() {
        this.allYearsTeachers = new HashMap<>();
        this.extraPointsByYear = new HashMap<>();
    }

    public void setYearPolicy(int year, boolean agreed, double extraPoints) {
        allYearsTeachers.put(year, agreed);
        extraPointsByYear.put(year, extraPoints);
    }

    public boolean isExtraAllowed(int year) {
        return allYearsTeachers.getOrDefault(year, false);
    }

    public double getExtraPoints(int year) {
        return extraPointsByYear.getOrDefault(year, 0.0);
    }
}
