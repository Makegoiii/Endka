package com.example.rpo.controller;
import com.example.rpo.dto.TaskDTO;
import com.example.rpo.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public TaskDTO createTask(@RequestBody TaskDTO taskDTO){
        return taskService.create(taskDTO);
    }

    @GetMapping
    public List<TaskDTO> getAllTasks(){
        return taskService.getAll();
    }

    @GetMapping("/{id}")
    public TaskDTO getById(@PathVariable Long id){
        return taskService.getById(id);
    }

    @PutMapping("/{id}")
    public TaskDTO updateById(@PathVariable Long id, @RequestBody TaskDTO taskDTO){
        return taskService.update(id, taskDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        taskService.delete(id);
    }
}
