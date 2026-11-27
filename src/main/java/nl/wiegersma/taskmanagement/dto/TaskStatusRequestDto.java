package nl.wiegersma.taskmanagement.dto;

import lombok.Data;
import nl.wiegersma.taskmanagement.enums.TaskStatus;

@Data
public class TaskStatusRequestDto {
    private TaskStatus status;
}
