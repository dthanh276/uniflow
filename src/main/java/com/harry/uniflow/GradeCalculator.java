package com.harry.uniflow;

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

    public HurdleStatus hurdleStatus(List<Assessment> assessments) {
        boolean isPending = false;
        for (Assessment a : assessments) {
            if (a.getHurdle() == null)
                continue;
            if (a.isMarked()) {
                if (a.getMark() < a.getHurdle())
                    return HurdleStatus.FAILED;
            }else isPending = true;
        }
        if (isPending) {
            return HurdleStatus.PENDING;
        }
        return HurdleStatus.PASSED;
    }
    public int finalMark(List<Assessment> assessments){
        if (assessments.isEmpty()) throw new IllegalStateException("All asessments are not markeed");
        for (Assessment a:assessments){
            if (!a.isMarked()) throw new IllegalStateException("Some assessments are not marked");
        }
        double banked = bankedMark(assessments);
        double cleaned = Math.round(banked*1000000)/1000000.0;
        int rounded = (int) Math.round(cleaned);
        return rounded;
    }
    public GradeBand finalGradeBand(List<Assessment> assessments){
        int mark = finalMark(assessments);
        return GradeBand.fromMark(mark);
    }
}
