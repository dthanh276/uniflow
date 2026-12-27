package com.harry.uniflow;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Optional;
import java.util.List;

@RestController
public class SubjectController {
    private final SubjectRepository subjectRepository;

    public SubjectController(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    
    }
    @ExceptionHandler(DuplicateSubjectException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleConflict(DuplicateSubjectException e){
        return e.getMessage();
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
    @PostMapping("/subjects")
    @ResponseStatus(HttpStatus.CREATED)
    public Subject create(@RequestBody Subject subject){
        subjectRepository.save(subject);
        return subject;
    }
}
