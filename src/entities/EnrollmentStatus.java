package entities;

public enum EnrollmentStatus {

    ACTIVE("Active"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled");

    private final String status;

    EnrollmentStatus(String displayName) {
        this.status = displayName;
    }

    public String getDisplayName() {
        return status;
    }
}
