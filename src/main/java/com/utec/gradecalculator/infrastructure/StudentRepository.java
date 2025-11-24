package com.utec.gradecalculator.infrastructure;

import java.util.HashMap;
import java.util.Map;

import com.utec.gradecalculator.domain.Student;

public class StudentRepository {
    private Map<String, Student> students = new HashMap<>();

    public void save(Student student) {
        students.put(student.getId(), student);
    }

    public Student findById(String id) {
        return students.get(id);
    }
}
