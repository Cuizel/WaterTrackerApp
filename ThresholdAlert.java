package alertnotification.entity;

/**
 * Subclass triggered when a fixture or household exceeds a litre threshold (e.g., 1500 L).
 */
public class ThresholdAlert extends WaterAlert {
    private String fixtureName;
    private double thresholdLitres;

    public ThresholdAlert(String alertID, String timestamp, String fixtureName,
                          double recordedLitres, double thresholdLitres) {
        super(alertID, timestamp,
                (recordedLitres >= thresholdLitres * 1.5) ? AlertSeverity.CRITICAL : AlertSeverity.WARNING,
                recordedLitres);
        setFixtureName(fixtureName);
        setThresholdLitres(thresholdLitres);
    }

    public String getFixtureName() {
        return fixtureName;
    }

    public void setFixtureName(String fixtureName) {
        if (fixtureName == null || fixtureName.trim().isEmpty()) {
            throw new IllegalArgumentException("Fixture name cannot be empty.");
        }
        this.fixtureName = fixtureName.trim();
    }

    public double getThresholdLitres() {
        return thresholdLitres;
    }

    public void setThresholdLitres(double thresholdLitres) {
        if (thresholdLitres <= 0) {
            this.thresholdLitres = 1500.0; // default threshold from project testing
        } else {
            this.thresholdLitres = thresholdLitres;
        }
    }

    @Override
    public String getAlertType() {
        return "High-Usage Threshold Alert";
    }

    @Override
    public String generateNotificationMessage() {
        double excess = getRecordedLitres() - thresholdLitres;
        return fixtureName + " used " + String.format("%.1f", getRecordedLitres())
                + " L (exceeded " + String.format("%.1f", thresholdLitres)
                + " L limit by " + String.format("%.1f", excess) + " L).";
    }
}
