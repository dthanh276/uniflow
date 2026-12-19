package com.harry.uniflow;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Optional;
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
    @GetMapping("/subjects/{code}")
    public ResponseEntity<Subject> getSubject(@PathVariable String code){
        Optional<Subject> subject = subjects.stream().filter(s->s.code().equalsIgnoreCase(code)).findFirst();
        return ResponseEntity.of(subject);
    }
}
