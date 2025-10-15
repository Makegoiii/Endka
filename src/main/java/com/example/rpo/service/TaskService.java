package com.example.rpo.service;

import com.example.rpo.dto.TaskDTO;
import java.util.List;

public interface TaskService {
    List<TaskDTO> getAll();
    TaskDTO getById(Long id);
    void create(TaskDTO taskDTO);
    void updateTask(Long id, TaskDTO taskDTO);
    void delete(Long id);
}
