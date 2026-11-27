package nl.wiegersma.taskmanagement.service;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.ProjectRequestDto;
import nl.wiegersma.taskmanagement.dto.ProjectResponseDto;
import nl.wiegersma.taskmanagement.entity.Projects;
import nl.wiegersma.taskmanagement.exceptions.RecordNotFoundException;
import nl.wiegersma.taskmanagement.mapper.ProjectMapper;
import nl.wiegersma.taskmanagement.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;


@Transactional
@RequiredArgsConstructor
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;


    public ProjectResponseDto createProject(ProjectRequestDto dto) {
        Projects entity = projectMapper.toEntity(dto);
        Projects saved = projectRepository.save(entity);
        return projectMapper.toDto(saved);
    }

    public ProjectResponseDto getProjectById(@PathVariable Long id){
        Projects entity = projectRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("can't find project by id " + id));
        return projectMapper.toDto(entity);
    }

    public List<ProjectResponseDto> getAllProjects(){
        List<Projects> projectsList = projectRepository.findAll();
        return projectMapper.toDtoList(projectsList);
    }

}
