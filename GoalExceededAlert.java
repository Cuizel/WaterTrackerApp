package alertnotification.entity;

/**
 * Subclass triggered when household usage exceeds a WaterGoal target.
 */
public class GoalExceededAlert extends WaterAlert {
    private String goalName;
    private double targetLitres;

    public GoalExceededAlert(String alertID, String timestamp, String goalName,
                             double recordedLitres, double targetLitres) {
        super(alertID, timestamp, AlertSeverity.CRITICAL, recordedLitres);
        setGoalName(goalName);
        setTargetLitres(targetLitres);
    }

    public String getGoalName() {
        return goalName;
    }

    public void setGoalName(String goalName) {
        if (goalName == null || goalName.trim().isEmpty()) {
            throw new IllegalArgumentException("Goal name cannot be empty.");
        }
        this.goalName = goalName.trim();
    }

    public double getTargetLitres() {
        return targetLitres;
    }

    public void setTargetLitres(double targetLitres) {
        this.targetLitres = (targetLitres <= 0) ? 100.0 : targetLitres;
    }

    @Override
    public String getAlertType() {
        return "Goal Exceeded Alert";
    }

    @Override
    public String generateNotificationMessage() {
        return "Goal '" + goalName + "' exceeded! Usage is "
                + String.format("%.1f", getRecordedLitres()) + " L vs target "
                + String.format("%.1f", targetLitres) + " L.";
    }
}
