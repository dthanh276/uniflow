package com.harry.uniflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import org.springframework.stereotype.Repository;

@Repository
public class AssessmentRepository {
    private final Map<String,List<Assessment>> assessments = new HashMap<>();

    public void add(String code,Assessment assessment){
        code = code.toUpperCase();
        assessments.computeIfAbsent(code,k->new ArrayList<Assessment>()).add(assessment);
    }

    public List<Assessment> findBySubject(String code){
        code = code.toUpperCase();
        List<Assessment> result = assessments.getOrDefault(code,List.of());
        return List.copyOf(result);
    }
}
