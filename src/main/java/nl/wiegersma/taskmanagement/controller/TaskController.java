package nl.wiegersma.taskmanagement.controller;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.TaskRequestDto;
import nl.wiegersma.taskmanagement.dto.TaskResponseDto;
import nl.wiegersma.taskmanagement.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Data
@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/task")
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    ResponseEntity<List<TaskResponseDto>> getAllTasks() {
        List<TaskResponseDto> dtoList = taskService.getAllTasks();
        return ResponseEntity.status(HttpStatus.OK).body(dtoList);
    }

    @GetMapping("/{id}")
    ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id) {
        TaskResponseDto dto = taskService.getTaskById(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PostMapping
    ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto dto, @AuthenticationPrincipal Jwt jwt) {
        TaskResponseDto created = taskService.createTask(dto, jwt);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/{id}/next-status")
    ResponseEntity<TaskResponseDto> nextTaskStatus(@PathVariable Long id) {
        TaskResponseDto updated = taskService.nextTaskStatus(id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @PatchMapping("/{id}/prev-status")
    ResponseEntity<TaskResponseDto> prevTaskStatus(@PathVariable Long id) {
        TaskResponseDto updated = taskService.prevTaskStatus(id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @PatchMapping("/{id}/next-priority")
    ResponseEntity<TaskResponseDto> nextPriority(@PathVariable Long id) {
        TaskResponseDto updated = taskService.nextPriority(id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @PatchMapping("/{id}/prev-priority")
    ResponseEntity<TaskResponseDto> prevPriority(@PathVariable Long id) {
        TaskResponseDto updated = taskService.prevPriority(id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
