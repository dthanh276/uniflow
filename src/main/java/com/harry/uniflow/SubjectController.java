package com.harry.uniflow;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@RestController
public class SubjectController {
    private final List<Subject> subjects = List.of(
        new Subject("COMP2021","DSA"),
        new Subject("COMP2019","OSP"));
    @GetMapping("/subjects")
    public List<Subject> getAllSubjects(){
        return subjects;
    }
}
