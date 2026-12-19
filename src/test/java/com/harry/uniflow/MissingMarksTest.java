package com.harry.uniflow;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class MissingMarksTest {

    private static final double DELTA = 0.001;
    private final GradeCalculator calc = new GradeCalculator();

    private List<Assessment> quizMarkedAssignmentMissedFinalPending() {
        return List.of(
                new Assessment("Quiz", 10, 80.0, null),
                new Assessment("Assignment", 20, 0.0, null),
                new Assessment("Final", 70, null, null));
    }

    private List<Assessment> allMissed() {
        return List.of(
                new Assessment("Quiz", 10, 0.0, null),
                new Assessment("Assignment", 20, 0.0, null),
                new Assessment("Final", 70, 0.0, null));
    }

   
    @Test
    void bankedMark_missedAssessmentAddsNothing() {
        assertEquals(8.0, calc.bankedMark(quizMarkedAssignmentMissedFinalPending()), DELTA);
    }

    
    @Test
    void highestAchievable_missedAssessmentLosesFullWeight() {
        assertEquals(78.0, calc.highestAchievable(quizMarkedAssignmentMissedFinalPending()), DELTA);
    }

    
    @Test
    void requiredOnRemaining_missedAssessmentNotCountedAsRemaining() {
        assertEquals(60.0, calc.requiredOnRemaining(quizMarkedAssignmentMissedFinalPending(), 50), DELTA);
    }

    
    @Test
    void hurdleStatus_missedHurdleAssessment_failed() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 30, 80.0, null),
                new Assessment("Final", 70, 0.0, null, 40.0));
        assertEquals(HurdleStatus.FAILED, calc.hurdleStatus(list));
    }

    
    @Test
    void constructor_acceptsZeroMark() {
        assertDoesNotThrow(() -> new Assessment("Assignment", 20, 0.0, null));
    }

    @Test
    void constructor_rejectsNegativeMark() {
        assertThrows(IllegalArgumentException.class,
                () -> new Assessment("Assignment", 20, -1.0, null));
    }


    @Test
    void allMissed_bankedAndHighestAreZero() {
        List<Assessment> list = allMissed();
        assertAll(
                () -> assertEquals(0.0, calc.bankedMark(list), DELTA),
                () -> assertEquals(0.0, calc.highestAchievable(list), DELTA));
    }

    @Test
    void allMissed_requiredOnRemaining_throwsIllegalState() {
        assertThrows(IllegalStateException.class,
                () -> calc.requiredOnRemaining(allMissed(), 50));
    }
}