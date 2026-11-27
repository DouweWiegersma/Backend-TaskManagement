package nl.wiegersma.taskmanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import nl.wiegersma.taskmanagement.enums.Priority;
import nl.wiegersma.taskmanagement.enums.TaskStatus;

import java.time.LocalDate;


@Getter
@Setter
public class TaskRequestDto {

    @NotBlank
    private String title;
    @NotBlank
    private String description;
    private TaskStatus status;
    private Priority priority;
    @JsonFormat(pattern = "dd-MM-yyyy")
    @NotNull
    private LocalDate dueDate;
    private Long projectId;
    @NotBlank
    private String assigneeId;

}
