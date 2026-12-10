package goalsetting.entity;

/**
 * Abstract parent class for water-saving goals.
 * Demonstrates encapsulation, validation, and abstraction (Practicals 9, 11, 12).
 */
public abstract class WaterGoal {
    private String goalID;
    private String goalName;
    private double targetLitres;
    private double actualLitres;

    public WaterGoal() {
        this.goalID = "G000";
        this.goalName = "Default Goal";
        this.targetLitres = 100.0;
        this.actualLitres = 0.0;
    }

    public WaterGoal(String goalID, String goalName, double targetLitres, double actualLitres) {
        setGoalID(goalID);
        setGoalName(goalName);
        setTargetLitres(targetLitres);
        setActualLitres(actualLitres);
    }

    public String getGoalID() {
        return goalID;
    }

    public void setGoalID(String goalID) {
        if (goalID == null || goalID.trim().isEmpty()) {
            throw new IllegalArgumentException("Goal ID cannot be empty.");
        }
        this.goalID = goalID.trim();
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
        if (targetLitres <= 0 || Double.isNaN(targetLitres) || Double.isInfinite(targetLitres)) {
            System.out.println("Invalid target litres. Set to 100.0 L by default.");
            this.targetLitres = 100.0;
        } else {
            this.targetLitres = targetLitres;
        }
    }

    public double getActualLitres() {
        return actualLitres;
    }

    public void setActualLitres(double actualLitres) {
        if (actualLitres < 0 || Double.isNaN(actualLitres) || Double.isInfinite(actualLitres)) {
            System.out.println("Invalid actual litres. Set to 0.0 L by default.");
            this.actualLitres = 0.0;
        } else {
            this.actualLitres = actualLitres;
        }
    }

    /**
     * Adds water usage to the current actual litres.
     */
    public void addUsage(double litres) {
        if (litres > 0) {
            this.actualLitres += litres;
        }
    }

    /**
     * Calculates percentage of target used.
     */
    public double getUsagePercentage() {
        return (actualLitres / targetLitres) * 100.0;
    }

    /**
     * Evaluates current goal status using selection statements (Practical 3).
     */
    public GoalStatus evaluateStatus() {
        double ratio = actualLitres / targetLitres;
        if (ratio > 1.0) {
            return GoalStatus.EXCEEDED;
        } else if (ratio >= 0.8) {
            return GoalStatus.WARNING_NEAR_LIMIT;
        } else {
            return GoalStatus.ON_TRACK;
        }
    }

    /**
     * Abstract method overridden by subclasses to return the goal period type.
     */
    public abstract String getPeriodType();

    /**
     * Abstract method overridden by subclasses to calculate remaining allowance (or overage).
     */
    public abstract double calculateRemainingAllowance();

    public void displayDetails() {
        System.out.println("Goal ID       : " + goalID);
        System.out.println("Goal Name     : " + goalName);
        System.out.println("Period Type   : " + getPeriodType());
        System.out.printf("Target Limit  : %.1f L%n", targetLitres);
        System.out.printf("Actual Usage  : %.1f L (%.1f%%)%n", actualLitres, getUsagePercentage());
        System.out.println("Status        : " + evaluateStatus());
    }

    @Override
    public String toString() {
        return getPeriodType() + " [" + goalID + "] " + goalName
                + " (" + actualLitres + " / " + targetLitres + " L) - " + evaluateStatus();
    }
}
