package alertnotification.view;

import alertnotification.entity.WaterAlert;

/**
 * View class responsible for printing Alert and Notification Simulation menus and alerts.
 */
public class AlertView {

    public void showMenu(double currentThreshold) {
        System.out.println("\n=== Alert & Notification Simulation Menu ===");
        System.out.printf("Current Usage Threshold: %.1f L%n", currentThreshold);
        System.out.println("1. Simulate fixture threshold alert check");
        System.out.println("2. Simulate alerts from Water-Saving Goals");
        System.out.println("3. Update usage alert threshold");
        System.out.println("4. View all triggered notifications");
        System.out.println("5. Return to main menu");
    }

    public void showSingleNotification(WaterAlert alert) {
        System.out.println("\n*** NOTIFICATION TRIGGERED ***");
        System.out.println("Type: " + alert.getAlertType()); // Polymorphic call
        System.out.println(alert.toString());
        System.out.println("******************************");
    }

    public void showAllAlerts(WaterAlert[] alerts) {
        if (alerts.length == 0) {
            System.out.println("No alerts have been triggered yet.");
            return;
        }
        System.out.println("\n===== TRIGGERED ALERTS & NOTIFICATIONS =====");
        for (int i = 0; i < alerts.length; i++) {
            System.out.println((i + 1) + ". [" + alerts[i].getAlertType() + "] " + alerts[i].toString());
        }
        System.out.println("============================================");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
