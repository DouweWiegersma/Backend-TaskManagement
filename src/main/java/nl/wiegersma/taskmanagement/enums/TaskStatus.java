package nl.wiegersma.taskmanagement.enums;

public enum TaskStatus {
    PLANNED,
    ACTIVE,
    COMPLETED,
    ARCHIVED,
    CANCELED;

    public TaskStatus nextStatus() {
        return switch (this) {
            case PLANNED -> ACTIVE;
            case ACTIVE -> COMPLETED;
            case COMPLETED -> ARCHIVED;
            case ARCHIVED, CANCELED -> this;
        };
    }

    public TaskStatus prevStatus() {
        return switch (this) {
            case CANCELED -> ARCHIVED;
            case ARCHIVED -> COMPLETED;
            case COMPLETED -> ACTIVE;
            case ACTIVE -> PLANNED;
            case PLANNED -> this;
        };
    }
}