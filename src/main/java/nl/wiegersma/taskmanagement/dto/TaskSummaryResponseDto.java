package nl.wiegersma.taskmanagement.dto;

import lombok.Data;
import nl.wiegersma.taskmanagement.enums.TaskStatus;

@Data
public class TaskSummaryResponseDto {

    private Long taskId;
    private String title;
    private TaskStatus status;
}
