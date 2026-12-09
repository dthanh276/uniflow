import java.util.List;
import java.util.Map;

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

    // 100 minus points lost on marked assessments; weight not entered yet counts as
    // still achievable
    public double highestAchievable(List<Assessment> assessments) {
        double totalPercentTook = 0.0;
        for (Assessment a : assessments) {
            if (a.isMarked()) {
                totalPercentTook += a.getWeightPercent();
            }
        }
        return 100.0 - (totalPercentTook - bankedMark(assessments));
    }

    // raw % needed on remaining work; >100 = impossible, <=0 = already secured
    public double requiredOnRemaining(List<Assessment> assessments, double target) {
        if (target < 0 || target > 100)
            throw new IllegalArgumentException("Invalid target");
        double banked = bankedMark(assessments);
        double pointsNeeded = target - banked;
        double weightLeft = highestAchievable(assessments) - banked;

        if (weightLeft <= 0.001)
            throw new IllegalStateException("Your mark is finalized");
        double required = pointsNeeded / weightLeft * 100;
        return required;

    }
}