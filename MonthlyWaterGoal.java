package goalsetting.entity;

/**
 * Subclass representing a monthly water-saving target with a reduction percentage goal.
 */
public class MonthlyWaterGoal extends WaterGoal {
    private double reductionTargetPercent;

    public MonthlyWaterGoal(String goalID, String goalName, double targetLitres, double actualLitres, double reductionTargetPercent) {
        super(goalID, goalName, targetLitres, actualLitres);
        setReductionTargetPercent(reductionTargetPercent);
    }

    public double getReductionTargetPercent() {
        return reductionTargetPercent;
    }

    public void setReductionTargetPercent(double reductionTargetPercent) {
        if (reductionTargetPercent < 0 || reductionTargetPercent > 100) {
            System.out.println("Invalid reduction percentage. Set to 10.0% by default.");
            this.reductionTargetPercent = 10.0;
        } else {
            this.reductionTargetPercent = reductionTargetPercent;
        }
    }

    public double calculateTargetSavingLitres() {
        return getTargetLitres() * (reductionTargetPercent / 100.0);
    }

    @Override
    public String getPeriodType() {
        return "Monthly Goal";
    }

    @Override
    public double calculateRemainingAllowance() {
        return getTargetLitres() - getActualLitres();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Reduction Goal: %.1f%% (Save ~%.1f L)%n",
                reductionTargetPercent, calculateTargetSavingLitres());
    }
}
