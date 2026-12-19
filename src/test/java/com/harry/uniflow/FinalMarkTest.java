package com.harry.uniflow;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class FinalMarkTest {

    private final GradeCalculator calc = new GradeCalculator();

    private List<Assessment> single(double mark) {
        return List.of(new Assessment("Final", 100, mark, null));
    }

    @Test
    void doubleNoiseAtHalf_roundsUpToPass() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 30, 13.1, null),
                new Assessment("Final", 70, 65.1, null));
        assertEquals(50, calc.finalMark(list));
    }

    @Test
    void realValueJustBelowHalf_roundsDown() {
        assertEquals(49, calc.finalMark(single(49.497)));
    }

    @Test
    void belowHalf_roundsDown() {
        assertEquals(49, calc.finalMark(single(49.4)));
    }

    @Test
    void exactlyHalf_roundsUp() {
        assertEquals(50, calc.finalMark(single(49.5)));
    }

    @Test
    void fullMarks_is100() {
        assertEquals(100, calc.finalMark(single(100.0)));
    }

    @Test
    void pendingAssessment_throwsIllegalState() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 30, 80.0, null),
                new Assessment("Final", 70, null, null));
        assertThrows(IllegalStateException.class, () -> calc.finalMark(list));
    }

    @Test
    void emptyList_throwsIllegalState() {
        assertThrows(IllegalStateException.class, () -> calc.finalMark(List.of()));
    }

    @Test
    void finalGradeBand_clearlyInsideBand_isHD() {
        assertEquals(GradeBand.HD, calc.finalGradeBand(single(95.0)));
    }

    @Test
    void finalGradeBand_roundingLiftsIntoHigherBand_isHD() {
        assertEquals(GradeBand.HD, calc.finalGradeBand(single(84.5)));
    }

    @Test
    void finalGradeBand_justBelowRoundingPoint_staysD() {
        assertEquals(GradeBand.D, calc.finalGradeBand(single(84.4)));
    }

    @Test
    void finalGradeBand_pendingAssessment_throwsIllegalState() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 30, 80.0, null),
                new Assessment("Final", 70, null, null));
        assertThrows(IllegalStateException.class, () -> calc.finalGradeBand(list));
    }
}