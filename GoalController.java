package goalsetting.controller;

import goalsetting.entity.DailyWaterGoal;
import goalsetting.entity.MonthlyWaterGoal;
import goalsetting.entity.WaterGoal;
import goalsetting.service.GoalService;
import goalsetting.utilities.InputValidator;
import goalsetting.view.GoalView;

import java.util.Scanner;

/**
 * Controller class coordinating user interaction for the Goal-Setting Module.
 */
public class GoalController {
    private GoalService goalService;
    private GoalView goalView;

    public GoalController(GoalService goalService, GoalView goalView) {
        this.goalService = goalService;
        this.goalView = goalView;
    }

    public void run(Scanner sc) {
        int choice;
        do {
            goalView.showMenu();
            choice = InputValidator.readIntInRange(sc, "Enter choice (1-4): ", 1, 4);

            switch (choice) {
                case 1:
                    createGoal(sc);
                    break;
                case 2:
                    updateUsage(sc);
                    break;
                case 3:
                    goalView.showDetailedReport(goalService.getAllGoals());
                    break;
                case 4:
                    goalView.showMessage("Returning to Main Menu...");
                    break;
                default:
                    goalView.showMessage("Invalid choice. Please enter 1 to 4.");
            }
        } while (choice != 4);
    }

    private void createGoal(Scanner sc) {
        System.out.println("\nSelect Goal Type: 1. Daily Goal  2. Monthly Goal");
        int type = InputValidator.readIntInRange(sc, "Enter type (1-2): ", 1, 2);
        String id = InputValidator.readNonEmptyString(sc, "Enter Goal ID (e.g., G01): ");
        String name = InputValidator.readNonEmptyString(sc, "Enter Goal Name (e.g., Household Limit): ");
        double target = InputValidator.readPositiveDouble(sc, "Enter Target Limit (Litres): ");
        double actual = InputValidator.readNonNegativeDouble(sc, "Enter Current Actual Usage (Litres): ");

        WaterGoal goal;
        if (type == 1) {
            int members = InputValidator.readIntInRange(sc, "Enter number of household members: ", 1, 50);
            goal = new DailyWaterGoal(id, name, target, actual, members);
        } else {
            double reduction = InputValidator.readNonNegativeDouble(sc, "Enter target reduction percentage (e.g., 15): ");
            goal = new MonthlyWaterGoal(id, name, target, actual, reduction);
        }

        if (goalService.addGoal(goal)) {
            goalView.showMessage("Goal added successfully!");
        } else {
            goalView.showMessage("Could not add goal (duplicate ID or storage full).");
        }
    }

    private void updateUsage(Scanner sc) {
        WaterGoal[] goals = goalService.getAllGoals();
        goalView.showGoalsList(goals);
        if (goals.length == 0) {
            return;
        }
        int selected = InputValidator.readIntInRange(sc, "Select goal number: ", 1, goals.length);
        double litres = InputValidator.readPositiveDouble(sc, "Enter additional water usage (Litres): ");
        if (goalService.recordUsageForGoal(selected - 1, litres)) {
            goalView.showMessage("Usage updated! Current status: " + goals[selected - 1].evaluateStatus());
        } else {
            goalView.showMessage("Failed to update usage.");
        }
    }
}
