package com.harry.uniflow;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class AssessmentController {
    private final SubjectRepository subjectRepository;
    private final AssessmentRepository assessmentRepository;

    public AssessmentController(SubjectRepository subjectRepository,AssessmentRepository assessmentRepository){
        this.subjectRepository = subjectRepository;
        this.assessmentRepository = assessmentRepository;
    }

    
    @GetMapping("/subjects/{code}/assessments")
    public ResponseEntity<List<AssessmentResponse>> findAll(@PathVariable String code){
        code = code.toUpperCase();
        if (subjectRepository.findByCode(code).isEmpty()) return ResponseEntity.notFound().build();
        List<AssessmentResponse> result = assessmentRepository.findBySubject(code).stream().map(AssessmentResponse::from).toList();
        return ResponseEntity.ok(result);
    }

    @PostMapping("/subjects/{code}/assessments")
    public ResponseEntity<AssessmentResponse> create(@PathVariable String code,@Valid @RequestBody CreateAssessmentRequest request){
        if (subjectRepository.findByCode(code).isEmpty()) return ResponseEntity.notFound().build();
        Assessment assessment = new Assessment(request.title(),request.weightPercent(),request.mark(),request.dueDate(),request.hurdle());
        assessmentRepository.add(code,assessment);
        return ResponseEntity.status(HttpStatus.CREATED).body(AssessmentResponse.from(assessment));
    }

}
