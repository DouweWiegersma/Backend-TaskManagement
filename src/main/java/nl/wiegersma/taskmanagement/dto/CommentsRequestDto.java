package nl.wiegersma.taskmanagement.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentsRequestDto {

    @NotBlank
    private String user_id;
    @NotBlank
    private String content;
    private Long task_id;

}
