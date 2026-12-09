import java.util.List;

public class GradeCalculator {
    public double bankedMark(List<Assessment> assessments) {
        double total = 0.0;
        for (Assessment a : assessments) {
            if (a.isMarked()) {
                total += a.getWeightedScore();
            }
        }
        return total;
    }

    // 100 minus points lost on marked assessments; weight not entered yet counts as still achievable
    public double highestAchievable(List<Assessment> assessments) {
        double totalPercentTook = 0.0;
        for (Assessment a : assessments) {
            if (a.isMarked()) {
                totalPercentTook += a.getWeightPercent();
            }
        }
        return 100.0 - (totalPercentTook - bankedMark(assessments));
    }
}