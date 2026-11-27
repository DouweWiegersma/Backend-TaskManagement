package nl.wiegersma.taskmanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;
import nl.wiegersma.taskmanagement.enums.Priority;
import nl.wiegersma.taskmanagement.enums.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@JsonPropertyOrder({
        "taskId",
        "title",
        "description",
        "status",
        "priority",
        "assigneeId",
        "dueDate",
        "createdById",
        "completedAt",
        "comments"
})
public class TaskResponseDto {

    private Long taskId;
    private String title;
    private String description;
    private TaskStatus status;
    private Priority priority;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dueDate;
    private String createdById;
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime completedAt;
    private String assigneeId;
    private List<CommentsResponseDto> comments;

}
