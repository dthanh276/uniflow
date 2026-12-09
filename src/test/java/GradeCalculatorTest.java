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
}