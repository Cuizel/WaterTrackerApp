package alertnotification.controller;

import alertnotification.entity.ThresholdAlert;
import alertnotification.service.AlertService;
import alertnotification.view.AlertView;
import goalsetting.service.GoalService;
import goalsetting.utilities.InputValidator;

import java.util.Scanner;

/**
 * Controller class coordinating the Alert and Notification Simulation Module.
 */
public class AlertController {
    private AlertService alertService;
    private AlertView alertView;
    private GoalService goalService;

    public AlertController(AlertService alertService, AlertView alertView, GoalService goalService) {
        this.alertService = alertService;
        this.alertView = alertView;
        this.goalService = goalService;
    }

    public void run(Scanner sc) {
        int choice;
        do {
            alertView.showMenu(alertService.getDefaultThresholdLitres());
            choice = InputValidator.readIntInRange(sc, "Enter choice (1-5): ", 1, 5);

            switch (choice) {
                case 1:
                    simulateFixtureCheck(sc);
                    break;
                case 2:
                    simulateFromGoals(sc);
                    break;
                case 3:
                    double newLimit = InputValidator.readPositiveDouble(sc, "Enter new threshold (Litres): ");
                    alertService.setDefaultThresholdLitres(newLimit);
                    alertView.showMessage("Threshold updated to " + newLimit + " L.");
                    break;
                case 4:
                    alertView.showAllAlerts(alertService.getAllAlerts());
                    break;
                case 5:
                    alertView.showMessage("Returning to Main Menu...");
                    break;
                default:
                    alertView.showMessage("Invalid choice. Please enter 1 to 5.");
            }
        } while (choice != 5);
    }

    private void simulateFixtureCheck(Scanner sc) {
        String fixture = InputValidator.readNonEmptyString(sc, "Enter fixture name (e.g., Washing Machine): ");
        double litres = InputValidator.readPositiveDouble(sc, "Enter simulated water usage (Litres): ");
        String date = InputValidator.readNonEmptyString(sc, "Enter date (e.g., 2026-12-09): ");

        ThresholdAlert alert = alertService.simulateThresholdCheck(fixture, litres, date);
        if (alert != null) {
            alertView.showSingleNotification(alert);
        } else {
            alertView.showMessage("Usage is within the safe threshold. No alert triggered.");
        }
    }

    private void simulateFromGoals(Scanner sc) {
        if (goalService.getGoalCount() == 0) {
            alertView.showMessage("No goals found. Please create a goal in the Goal-Setting Module first.");
            return;
        }
        String date = InputValidator.readNonEmptyString(sc, "Enter simulation date (e.g., 2026-12-09): ");
        int count = alertService.simulateGoalAlerts(goalService.getAllGoals(), date);
        alertView.showMessage(count + " goal-exceeded alert(s) generated.");
        if (count > 0) {
            alertView.showAllAlerts(alertService.getAllAlerts());
        }
    }
}
