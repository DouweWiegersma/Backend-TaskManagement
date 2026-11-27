package nl.wiegersma.taskmanagement.mapper;
import nl.wiegersma.taskmanagement.dto.ProjectRequestDto;
import nl.wiegersma.taskmanagement.dto.ProjectResponseDto;
import nl.wiegersma.taskmanagement.entity.Projects;
import nl.wiegersma.taskmanagement.entity.Tasks;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring",  uses = TaskMapper.class)
public interface ProjectMapper {

        Projects toEntity(ProjectRequestDto dto);

        @Mapping(source = "id", target = "projectId")
        ProjectResponseDto toDto(Projects entity);

        @Mapping(source = "id", target = "projectId")
        List<ProjectResponseDto> toDtoList(List<Projects> entity);

        void updateEntity(ProjectRequestDto dto, @MappingTarget Tasks task);
}
