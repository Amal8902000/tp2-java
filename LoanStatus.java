public enum LoanStatus {
    ONGOING,
    RETURNED,
    LATE;

    public boolean canTransitionTo(LoanStatus next) {
        if (this == ONGOING && next == RETURNED) return true;
        if (this == ONGOING && next == LATE) return true;
        return false;
    }

    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }
}
