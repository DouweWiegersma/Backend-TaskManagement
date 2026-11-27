package nl.wiegersma.taskmanagement.dto;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


import java.time.LocalDate;

@Data
public class ProjectRequestDto {


    @NotBlank
    private String name;
    @NotBlank
    private String description;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate start_Date;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate end_Date;

}
