package com.harry.uniflow;

import java.time.LocalDate;

public record AssessmentResponse(String title, double weightPercent, Double mark, LocalDate dueDate, Double hurdle,Double weightedScore) {
    public static AssessmentResponse from(Assessment assessment){
        Double weightedScore = assessment.isMarked() ? assessment.getWeightedScore() : null;
        return new AssessmentResponse(assessment.getTitle(),assessment.getWeightPercent(),assessment.getMark(),assessment.getDueDate(),assessment.getHurdle(),weightedScore);
    }
}
