package alertnotification.entity;

/**
 * Abstract parent class for water usage alerts.
 * Demonstrates encapsulation, inheritance, and polymorphism (Practicals 9, 11, 12).
 */
public abstract class WaterAlert {
    private String alertID;
    private String timestamp;
    private AlertSeverity severity;
    private double recordedLitres;

    public WaterAlert(String alertID, String timestamp, AlertSeverity severity, double recordedLitres) {
        setAlertID(alertID);
        setTimestamp(timestamp);
        setSeverity(severity);
        setRecordedLitres(recordedLitres);
    }

    public String getAlertID() {
        return alertID;
    }

    public void setAlertID(String alertID) {
        if (alertID == null || alertID.trim().isEmpty()) {
            throw new IllegalArgumentException("Alert ID cannot be empty.");
        }
        this.alertID = alertID.trim();
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        if (timestamp == null || timestamp.trim().isEmpty()) {
            throw new IllegalArgumentException("Timestamp cannot be empty.");
        }
        this.timestamp = timestamp.trim();
    }

    public AlertSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(AlertSeverity severity) {
        this.severity = (severity == null) ? AlertSeverity.INFO : severity;
    }

    public double getRecordedLitres() {
        return recordedLitres;
    }

    public void setRecordedLitres(double recordedLitres) {
        if (recordedLitres < 0 || Double.isNaN(recordedLitres) || Double.isInfinite(recordedLitres)) {
            this.recordedLitres = 0.0;
        } else {
            this.recordedLitres = recordedLitres;
        }
    }

    /**
     * Abstract method overridden by subclasses to classify the alert.
     */
    public abstract String getAlertType();

    /**
     * Abstract method overridden by subclasses to generate a formatted notification message.
     */
    public abstract String generateNotificationMessage();

    @Override
    public String toString() {
        return "[" + severity + "] (" + alertID + " - " + timestamp + ") " + generateNotificationMessage();
    }
}
