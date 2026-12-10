package goalsetting.entity;

/**
 * Subclass representing a daily water-saving target per household member.
 */
public class DailyWaterGoal extends WaterGoal {
    private int householdMembers;

    public DailyWaterGoal(String goalID, String goalName, double targetLitres, double actualLitres, int householdMembers) {
        super(goalID, goalName, targetLitres, actualLitres);
        setHouseholdMembers(householdMembers);
    }

    public int getHouseholdMembers() {
        return householdMembers;
    }

    public void setHouseholdMembers(int householdMembers) {
        if (householdMembers <= 0) {
            System.out.println("Invalid household members count. Set to 1 by default.");
            this.householdMembers = 1;
        } else {
            this.householdMembers = householdMembers;
        }
    }

    public double getTargetPerPerson() {
        return getTargetLitres() / householdMembers;
    }

    @Override
    public String getPeriodType() {
        return "Daily Goal";
    }

    @Override
    public double calculateRemainingAllowance() {
        return getTargetLitres() - getActualLitres();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Members       : " + householdMembers);
        System.out.printf("Target/Person : %.1f L/day%n", getTargetPerPerson());
    }
}
