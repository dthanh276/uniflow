import java.util.Comparator;
import java.util.List;

public class BestQuiz {
    public List<Assessment> bestThreeQuiz(List<Assessment> assessments) {
        List<Assessment> result = assessments.stream()
                .filter(a -> a.isMarked())
                .sorted(Comparator.comparing(Assessment::getMark).reversed())
                .limit(3)
                .toList();

        if (result.size() < 3) {
            throw new IllegalStateException("fewer than 3 quizzes are marked");
        }
        return result;
    }
}