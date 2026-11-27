package nl.wiegersma.taskmanagement.mapper;
import nl.wiegersma.taskmanagement.dto.TaskRequestDto;
import nl.wiegersma.taskmanagement.dto.TaskResponseDto;
import nl.wiegersma.taskmanagement.entity.Tasks;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import java.util.List;

@Mapper(componentModel = "spring" , uses = CommentMapper.class)
public interface TaskMapper {

    Tasks toEntity(TaskRequestDto dto);

    @Mapping(source = "id", target = "taskId")
    TaskResponseDto toDto(Tasks task);

    @Mapping(source = "id", target = "taskId")
    List<TaskResponseDto> toDtoList(List<Tasks> taskList);

    void updateEntity(TaskRequestDto dto, @MappingTarget Tasks task);
}
