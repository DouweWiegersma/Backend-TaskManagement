package nl.wiegersma.taskmanagement.service;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.ProjectRequestDto;
import nl.wiegersma.taskmanagement.dto.ProjectResponseDto;
import nl.wiegersma.taskmanagement.entity.Projects;
import nl.wiegersma.taskmanagement.entity.Tasks;
import nl.wiegersma.taskmanagement.exceptions.RecordNotFoundException;
import nl.wiegersma.taskmanagement.mapper.ProjectMapper;
import nl.wiegersma.taskmanagement.repository.CommentRepository;
import nl.wiegersma.taskmanagement.repository.ProjectRepository;
import nl.wiegersma.taskmanagement.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;


@Transactional
@RequiredArgsConstructor
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final CommentRepository commentRepository;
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

    public void deleteProject(Long id) {
        Projects project = projectRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("can't find project by id " + id));
        List<Tasks> tasks = taskRepository.findByProject_Id(id);
        for (Tasks task : tasks) {
            commentRepository.deleteByTask_Id(task.getId());
            taskRepository.delete(task);
        }
        projectRepository.delete(project);
    }

}
