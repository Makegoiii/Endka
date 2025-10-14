package com.example.rpo.controller;
import com.example.rpo.dto.ProjectDTO;
import com.example.rpo.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    @PostMapping
    public ProjectDTO createProject(@RequestBody ProjectDTO projectDTO){
        return projectService.create(projectDTO);
    }

    @GetMapping
    public List<ProjectDTO> getAllProjects(){
        return projectService.getAll();
    }

    @GetMapping("/{id}")
    public ProjectDTO getById(@PathVariable Long id){
        return projectService.getById(id);
    }

    @PutMapping("/{id}")
    public ProjectDTO updateById(@PathVariable Long id, @RequestBody ProjectDTO projectDTO ){
        return projectService.update(id, projectDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        projectService.delete(id);
    }

}
