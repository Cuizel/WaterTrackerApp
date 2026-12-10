package goalsetting.view;

import goalsetting.entity.GoalStatus;
import goalsetting.entity.WaterGoal;

/**
 * View class responsible for printing Goal-Setting menus and reports.
 */
public class GoalView {

    public void showMenu() {
        System.out.println("\n=== Water-Saving Goal-Setting Menu ===");
        System.out.println("1. Create a new water-saving goal");
        System.out.println("2. Update actual water usage for a goal");
        System.out.println("3. View all goals & progress comparison");
        System.out.println("4. Return to main menu");
    }

    public void showGoalsList(WaterGoal[] goals) {
        if (goals.length == 0) {
            System.out.println("No water-saving goals set yet.");
            return;
        }
        System.out.println("\n--- Saved Water-Saving Goals ---");
        for (int i = 0; i < goals.length; i++) {
            System.out.println((i + 1) + ". " + goals[i].toString());
        }
    }

    public void showDetailedReport(WaterGoal[] goals) {
        if (goals.length == 0) {
            System.out.println("No water-saving goals to report.");
            return;
        }
        System.out.println("\n===== WATER-SAVING GOAL PROGRESS REPORT =====");
        for (int i = 0; i < goals.length; i++) {
            WaterGoal g = goals[i];
            System.out.println("---------------------------------------------");
            g.displayDetails(); // Polymorphic call
            double remaining = g.calculateRemainingAllowance();
            if (remaining >= 0) {
                System.out.printf("Remaining     : %.1f L under target%n", remaining);
            } else {
                System.out.printf("Exceeded by   : %.1f L over target!%n", Math.abs(remaining));
            }
            if (g.evaluateStatus() == GoalStatus.EXCEEDED) {
                System.out.println("SDG 6 Tip     : Reduce shower duration or run full laundry loads.");
            }
        }
        System.out.println("=============================================");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
