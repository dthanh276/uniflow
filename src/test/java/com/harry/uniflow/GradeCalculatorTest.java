package com.harry.uniflow;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

public class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @Test
    void oneMarkedQuiz_banked20_highest80() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 40.0, 50.0, LocalDate.of(2026, 12, 1)));

        assertAll(
                () -> assertEquals(20.0, calculator.bankedMark(list), 0.001),
                () -> assertEquals(80.0, calculator.highestAchievable(list), 0.001));
    }

    @Test
    void nothingMarked_banked0_highest100() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 40.0, null, LocalDate.of(2026, 12, 1)));

        assertAll(
                () -> assertEquals(0.0, calculator.bankedMark(list), 0.001),
                () -> assertEquals(100.0, calculator.highestAchievable(list), 0.001));
    }

    @Test
    void everythingMarked_bankedEqualsHighest() {
        List<Assessment> list = List.of(
                new Assessment("Quiz1", 20.0, 80.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Quiz2", 20.0, 50.0, LocalDate.of(2026, 12, 15)),
                new Assessment("Quiz3", 60.0, 70.0, LocalDate.of(2026, 12, 30)));

        assertAll(
                () -> assertEquals(68.0, calculator.bankedMark(list), 0.001),
                () -> assertEquals(68.0, calculator.highestAchievable(list), 0.001));
    }

    @Test
    void emptyList_banked0_highest100() {
        List<Assessment> list = List.of();

        assertAll(
                () -> assertEquals(0.0, calculator.bankedMark(list), 0.001),
                () -> assertEquals(100.0, calculator.highestAchievable(list), 0.001));
    }

    @Test
    void mixedMarkedAndUnmarked_banked34_highest84() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 20.0, 80.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Assignment", 30.0, 60.0, LocalDate.of(2026, 12, 15)),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertAll(
                () -> assertEquals(34.0, calculator.bankedMark(list), 0.001),
                () -> assertEquals(84.0, calculator.highestAchievable(list), 0.001));
    }

    @Test
    void required_oneFinalLeft_target75_needs82() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 20.0, 80.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Assignment", 30.0, 60.0, LocalDate.of(2026, 12, 15)),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertEquals(82.0, calculator.requiredOnRemaining(list, 75), 0.001);
    }

    @Test
    void required_twoLeft_target75_needs73point75() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 20.0, 80.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Assignment", 30.0, null, LocalDate.of(2026, 12, 15)),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertEquals(73.75, calculator.requiredOnRemaining(list, 75), 0.001);
    }

    @Test
    void required_nothingMarked_equalsTarget() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 20.0, null, LocalDate.of(2026, 12, 1)),
                new Assessment("Assignment", 30.0, null, LocalDate.of(2026, 12, 15)),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertEquals(75.0, calculator.requiredOnRemaining(list, 75), 0.001);
    }

    @Test
    void required_impossibleTarget_above100() {
        List<Assessment> list = List.of(
                new Assessment("Midterm", 50.0, 20.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertEquals(150.0, calculator.requiredOnRemaining(list, 85), 0.001);
    }

    @Test
    void required_alreadySecured_zeroOrBelow() {
        List<Assessment> list = List.of(
                new Assessment("Midterm", 50.0, 100.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Assignment", 30.0, 100.0, LocalDate.of(2026, 12, 15)),
                new Assessment("Final", 20.0, null, LocalDate.of(2026, 12, 30)));

        assertEquals(-25.0, calculator.requiredOnRemaining(list, 75), 0.001);
    }

    @Test
    void required_everythingMarked_throws() {
        List<Assessment> list = List.of(
                new Assessment("Midterm", 50.0, 80.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Final", 50.0, 60.0, LocalDate.of(2026, 12, 30)));

        assertThrows(IllegalStateException.class,
                () -> calculator.requiredOnRemaining(list, 75));
    }

    @Test
    void required_targetAbove100_throws() {
        List<Assessment> list = List.of(
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertThrows(IllegalArgumentException.class,
                () -> calculator.requiredOnRemaining(list, 120));
    }

    @Test
    void hurdle_noHurdles_passed() {
        List<Assessment> list = List.of(
                new Assessment("Quiz", 50.0, 20.0, LocalDate.of(2026, 12, 1)),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30)));

        assertEquals(HurdleStatus.PASSED, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_markAboveHurdle_passed() {
        List<Assessment> list = List.of(
                new Assessment("Final", 50.0, 60.0, LocalDate.of(2026, 12, 30), 40.0));

        assertEquals(HurdleStatus.PASSED, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_markBelowHurdle_failed() {
        List<Assessment> list = List.of(
                new Assessment("Final", 50.0, 30.0, LocalDate.of(2026, 12, 30), 40.0));

        assertEquals(HurdleStatus.FAILED, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_markExactlyAtHurdle_passed() {
        List<Assessment> list = List.of(
                new Assessment("Final", 50.0, 40.0, LocalDate.of(2026, 12, 30), 40.0));

        assertEquals(HurdleStatus.PASSED, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_notMarkedYet_pending() {
        List<Assessment> list = List.of(
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30), 40.0));

        assertEquals(HurdleStatus.PENDING, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_onePassedOnePending_pending() {
        List<Assessment> list = List.of(
                new Assessment("Practical", 30.0, 70.0, LocalDate.of(2026, 12, 1), 50.0),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30), 40.0));

        assertEquals(HurdleStatus.PENDING, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_oneFailedOnePending_failed() {
        List<Assessment> list = List.of(
                new Assessment("Practical", 30.0, 20.0, LocalDate.of(2026, 12, 1), 50.0),
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30), 40.0));

        assertEquals(HurdleStatus.FAILED, calculator.hurdleStatus(list));
    }

    @Test
    void hurdle_emptyList_passed() {
        assertEquals(HurdleStatus.PASSED, calculator.hurdleStatus(List.of()));
    }

    @Test
    void hurdle_pendingFirstThenFailed_failed() {
        List<Assessment> list = List.of(
                new Assessment("Final", 50.0, null, LocalDate.of(2026, 12, 30), 40.0),
                new Assessment("Practical", 30.0, 20.0, LocalDate.of(2026, 12, 1), 50.0));

        assertEquals(HurdleStatus.FAILED, calculator.hurdleStatus(list));
    }
}