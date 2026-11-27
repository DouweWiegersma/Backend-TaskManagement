package nl.wiegersma.taskmanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
@JsonPropertyOrder({"projectId",
"name",
"description",
"startDate",
"endDate",
"tasks"})
public class ProjectResponseDto {


    private String name;
    private Long projectId;
    private String description;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate startDate;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate endDate;
    private List<TaskResponseDto> tasks;

}
