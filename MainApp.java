package App;

import alertnotification.controller.AlertController;
import alertnotification.entity.ThresholdAlert;
import alertnotification.entity.WaterAlert;
import alertnotification.service.AlertService;
import alertnotification.view.AlertView;
import goalsetting.controller.GoalController;
import goalsetting.entity.DailyWaterGoal;
import goalsetting.entity.WaterGoal;
import goalsetting.service.GoalService;
import goalsetting.utilities.InputValidator;
import goalsetting.view.GoalView;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize services, views, and controllers
        GoalService goalService = new GoalService(20);
        GoalView goalView = new GoalView();
        GoalController goalController = new GoalController(goalService, goalView);

        AlertService alertService = new AlertService(50, 1500.0);
        AlertView alertView = new AlertView();
        AlertController alertController = new AlertController(alertService, alertView, goalService);

        // Short OOP demonstration (getters/setters, inheritance, polymorphism)
        System.out.println("=== OOP Demo: Goal-Setting & Alert Simulation ===");
        WaterGoal demoGoal = new DailyWaterGoal("G00", "Demo Daily Target", 300.0, 250.0, 3);
        demoGoal.setActualLitres(320.0); // setter usage
        System.out.println(demoGoal.toString()); // polymorphic call

        WaterAlert demoAlert = new ThresholdAlert("ALT-0", "2026-12-09", "Demo Washer", 1600.0, 1500.0);
        System.out.println(demoAlert.toString()); // polymorphic call

        // Main menu loop
        int choice;
        do {
            System.out.println("\n=== WaterTrackerApp Main Menu ===");
            System.out.println("1. Water-Saving Goal-Setting Module");
            System.out.println("2. Alert and Notification Simulation Module");
            System.out.println("3. Exit");
            choice = InputValidator.readIntInRange(sc, "Enter choice (1-3): ", 1, 3);

            switch (choice) {
                case 1:
                    goalController.run(sc);
                    break;
                case 2:
                    alertController.run(sc);
                    break;
                case 3:
                    System.out.println("Exiting WaterTrackerApp. Save water for SDG 6!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 3);

        sc.close();
    }
}
