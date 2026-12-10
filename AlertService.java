package alertnotification.service;

import alertnotification.entity.GoalExceededAlert;
import alertnotification.entity.ThresholdAlert;
import alertnotification.entity.WaterAlert;
import goalsetting.entity.GoalStatus;
import goalsetting.entity.WaterGoal;

/**
 * Service class that simulates and stores alerts in an array.
 * Never prints directly to the console.
 */
public class AlertService {
    private WaterAlert[] alerts;
    private int alertCount;
    private double defaultThresholdLitres;

    public AlertService(int capacity, double defaultThresholdLitres) {
        this.alerts = new WaterAlert[capacity];
        this.alertCount = 0;
        setDefaultThresholdLitres(defaultThresholdLitres);
    }

    public double getDefaultThresholdLitres() {
        return defaultThresholdLitres;
    }

    public void setDefaultThresholdLitres(double defaultThresholdLitres) {
        if (defaultThresholdLitres > 0) {
            this.defaultThresholdLitres = defaultThresholdLitres;
        } else {
            this.defaultThresholdLitres = 1500.0;
        }
    }

    public boolean addAlert(WaterAlert alert) {
        if (alert == null || alertCount >= alerts.length) {
            return false;
        }
        alerts[alertCount] = alert;
        alertCount++;
        return true;
    }

    /**
     * Simulates checking a fixture's usage against the configured threshold.
     * Returns the created ThresholdAlert if exceeded, or null if within limit.
     */
    public ThresholdAlert simulateThresholdCheck(String fixtureName, double usageLitres, String date) {
        if (usageLitres > defaultThresholdLitres) {
            String id = "ALT-" + (alertCount + 1);
            ThresholdAlert alert = new ThresholdAlert(id, date, fixtureName, usageLitres, defaultThresholdLitres);
            addAlert(alert);
            return alert;
        }
        return null;
    }

    /**
     * Simulates checking all WaterGoal objects and generates alerts for exceeded goals.
     */
    public int simulateGoalAlerts(WaterGoal[] goals, String date) {
        int generated = 0;
        for (int i = 0; i < goals.length; i++) {
            if (goals[i].evaluateStatus() == GoalStatus.EXCEEDED) {
                String id = "ALT-" + (alertCount + 1);
                GoalExceededAlert alert = new GoalExceededAlert(
                        id, date, goals[i].getGoalName(),
                        goals[i].getActualLitres(), goals[i].getTargetLitres());
                if (addAlert(alert)) {
                    generated++;
                }
            }
        }
        return generated;
    }

    public WaterAlert[] getAllAlerts() {
        WaterAlert[] active = new WaterAlert[alertCount];
        for (int i = 0; i < alertCount; i++) {
            active[i] = alerts[i];
        }
        return active;
    }
}
