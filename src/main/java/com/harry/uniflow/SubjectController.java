package com.harry.uniflow;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Optional;
import java.util.List;

@RestController
public class SubjectController {
    private final SubjectRepository subjectRepository;

    public SubjectController(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
        subjectRepository.save(new Subject("COMP2021", "DSA"));
        subjectRepository.save(new Subject("COMP2019", "OSP"));
    }

    @GetMapping("/subjects")
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @GetMapping("/subjects/{code}")
    public ResponseEntity<Subject> getSubject(@PathVariable String code) {
        Optional<Subject> subject = subjectRepository.findByCode(code);
        return ResponseEntity.of(subject);
    }
}
