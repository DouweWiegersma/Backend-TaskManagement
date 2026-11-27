package nl.wiegersma.taskmanagement.enums;

public enum Priority {

    LOW,
    MEDIUM,
    HIGH,
    URGENT,
    DONE;

    public Priority nextPriority() {
        return switch (this) {
            case LOW -> MEDIUM;
            case MEDIUM -> HIGH;
            case HIGH -> URGENT;
            case URGENT, DONE -> this;
        };
    }

    public Priority prevPriority() {
        return switch (this) {
            case DONE -> URGENT;
            case URGENT -> HIGH;
            case HIGH -> MEDIUM;
            case MEDIUM -> LOW;
            case LOW -> this;
        };
    }

}
