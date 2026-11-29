package nl.wiegersma.taskmanagement.controller;


import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.ProjectRequestDto;
import nl.wiegersma.taskmanagement.dto.ProjectResponseDto;
import nl.wiegersma.taskmanagement.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Data
@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/project")
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectResponseDto> createProject(@Valid @RequestBody ProjectRequestDto dto){
        ProjectResponseDto response = projectService.createProject(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> getProjectById(@PathVariable Long id){
        ProjectResponseDto response = projectService.getProjectById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDto>> getAllProjects(){
        List<ProjectResponseDto> response = projectService.getAllProjects();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
