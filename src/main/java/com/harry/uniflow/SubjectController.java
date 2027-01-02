package com.harry.uniflow;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.Optional;
import java.util.List;

@RestController
public class SubjectController {
    private final SubjectRepository subjectRepository;

    public SubjectController(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;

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
    public Subject create(@Valid @RequestBody CreateSubjectRequest request) {
        Subject subject = new Subject(request.code(), request.name());
        subjectRepository.save(subject);
        return subject;
    }

    @DeleteMapping("/subjects/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        if (subjectRepository.delete(code)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    @PutMapping("/subjects/{code}")
    public ResponseEntity<Subject> update(@PathVariable String code,@Valid @RequestBody UpdateSubjectRequest request){
        return ResponseEntity.of(subjectRepository.update(code,request.name()));

    }

}
