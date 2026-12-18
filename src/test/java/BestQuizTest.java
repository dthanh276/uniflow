import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class BestQuizTest {
    private final BestQuiz tool = new BestQuiz();

    @Test
    void four_Different_mark() {
        Assessment a1 = new Assessment("Quiz1", 10.0, 80.0, null);
        Assessment a2 = new Assessment("Quiz2", 10.0, 90.0, null);
        Assessment a3 = new Assessment("Quiz3", 10.0, 70.0, null);
        Assessment a4 = new Assessment("Quiz4", 10.0, 60.0, null);
        assertEquals(List.of(a2, a1, a3), tool.bestThreeQuiz(List.of(a1, a2, a3, a4)));
    }

    @Test
    void tied_Mark() {
        Assessment a1 = new Assessment("Quiz1", 10.0, 80.0, null);
        Assessment a2 = new Assessment("Quiz2", 10.0, 90.0, null);
        Assessment a3 = new Assessment("Quiz3", 10.0, 90.0, null);
        Assessment a4 = new Assessment("Quiz4", 10.0, 60.0, null);
        assertEquals(List.of(a2, a3, a1), tool.bestThreeQuiz(List.of(a1, a2, a3, a4)));
    }

    @Test
    void markZero_countsAsRealMark() {
        Assessment a1 = new Assessment("Quiz1", 10.0, 80.0, null);
        Assessment a2 = new Assessment("Quiz2", 10.0, 90.0, null);
        Assessment a3 = new Assessment("Quiz3", 10.0, 0.0, null);
        Assessment a4 = new Assessment("Quiz4", 10.0, 0.0, null);
        assertEquals(List.of(a2, a1, a3), tool.bestThreeQuiz(List.of(a1, a2, a3, a4)));
    }

    @Test
    void one_Not_Mark() {
        Assessment a1 = new Assessment("Quiz1", 10.0, 80.0, null);
        Assessment a2 = new Assessment("Quiz2", 10.0, 90.0, null);
        Assessment a3 = new Assessment("Quiz3", 10.0, 90.0, null);
        Assessment a4 = new Assessment("Quiz4", 10.0, null, null);
        assertEquals(List.of(a2, a3, a1), tool.bestThreeQuiz(List.of(a1, a2, a3, a4)));
    }

    @Test
    void less_than_three_marked() {
        Assessment a1 = new Assessment("Quiz1", 10.0, 80.0, null);
        Assessment a2 = new Assessment("Quiz2", 10.0, 90.0, null);
        Assessment a3 = new Assessment("Quiz3", 10.0, null, null);
        Assessment a4 = new Assessment("Quiz4", 10.0, null, null);
        assertThrows(IllegalStateException.class, () -> tool.bestThreeQuiz(List.of(a1, a2, a3, a4)));
    }

}
