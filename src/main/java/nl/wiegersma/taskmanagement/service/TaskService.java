package nl.wiegersma.taskmanagement.service;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.TaskRequestDto;
import nl.wiegersma.taskmanagement.dto.TaskResponseDto;
import nl.wiegersma.taskmanagement.entity.Projects;
import nl.wiegersma.taskmanagement.entity.Tasks;
import nl.wiegersma.taskmanagement.enums.TaskStatus;
import nl.wiegersma.taskmanagement.exceptions.RecordNotFoundException;
import nl.wiegersma.taskmanagement.mapper.TaskMapper;
import nl.wiegersma.taskmanagement.repository.CommentRepository;
import nl.wiegersma.taskmanagement.repository.ProjectRepository;
import nl.wiegersma.taskmanagement.repository.TaskRepository;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
@RequiredArgsConstructor
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final CommentRepository commentRepository;
    private final TaskMapper taskMapper;


    public List<TaskResponseDto> getAllTasks(){
        List<Tasks> taskList = taskRepository.findAll();
        return taskMapper.toDtoList(taskList);
    };


    public TaskResponseDto getTaskById(Long id) {
        Tasks task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("can't find task with id: " + id));
        return taskMapper.toDto(task);
    }

    public TaskResponseDto createTask(TaskRequestDto dto, Jwt jwt){
        dto.setStatus(TaskStatus.PLANNED);
        Tasks tasks = taskMapper.toEntity(dto);
        tasks.setCreatedById(jwt.getClaimAsString("preferred_username"));
        Projects project = projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new RecordNotFoundException("can't find project with this id"));
        tasks.setProject(project);
        Tasks createdTask = taskRepository.save(tasks);
        return taskMapper.toDto(createdTask);
    }

    public TaskResponseDto nextTaskStatus(Long id){
        Tasks task = taskRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("can't find task with id: " + id));
        task.setStatus(task.getStatus().nextStatus());

        if (task.getStatus() == TaskStatus.COMPLETED ||
                task.getStatus() == TaskStatus.ARCHIVED) {
            task.setCompletedAt(LocalDateTime.now());
        } else{
            task.setCompletedAt(null);
        }
        Tasks updated = taskRepository.save(task);
        return taskMapper.toDto(updated);
    }

    public TaskResponseDto prevTaskStatus(Long id){
        Tasks task = taskRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("can't find task with id: " + id));
        task.setStatus(task.getStatus().prevStatus());
        if (task.getStatus() == TaskStatus.COMPLETED ||
                task.getStatus() == TaskStatus.ARCHIVED) {
            task.setCompletedAt(LocalDateTime.now());
        } else{
            task.setCompletedAt(null);
        }
        Tasks updated = taskRepository.save(task);
        return taskMapper.toDto(updated);
    }

    public TaskResponseDto nextPriority(Long id){
        Tasks tasks = taskRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("can't find task with id: " + id));
        tasks.setPriority(tasks.getPriority().nextPriority());
        Tasks updated = taskRepository.save(tasks);
        return taskMapper.toDto(updated);
    }

    public TaskResponseDto prevPriority(Long id){
        Tasks tasks = taskRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("can't find task with id: " + id));
        tasks.setPriority(tasks.getPriority().prevPriority());
        Tasks updated = taskRepository.save(tasks);
        return taskMapper.toDto(updated);
    }

    public void deleteTask(Long id) {
        Tasks task = taskRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("can't find task with id: " + id));
        commentRepository.deleteByTask_Id(id);
        taskRepository.delete(task);
    }
}
