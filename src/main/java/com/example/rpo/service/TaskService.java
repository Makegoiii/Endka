package com.example.rpo.service;
import com.example.rpo.dto.TaskDTO;
import com.example.rpo.mapper.TaskMapper;
import com.example.rpo.model.Task;
import com.example.rpo.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private  final TaskMapper taskMapper;

    public TaskDTO create(TaskDTO taskDTO){
        Task task = taskMapper.toEntity(taskDTO);
        Task saved = taskRepository.save(task);
        return taskMapper.toDto(saved);
    }
    public List<TaskDTO>getAll(){
        return taskMapper.toDtoList(taskRepository.findAll());
    }

    public TaskDTO getById(Long id){
        return taskMapper.toDto(taskRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("oshibka" + id)));
    }

    public TaskDTO update(Long id, TaskDTO taskDTO){
        Task existing = taskRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("oshibka" + id));
        existing.setName(taskDTO.getName());
        existing.setStatus(taskDTO.getStatus());
        Task updated = taskRepository.save(existing);
        return taskMapper.toDto(updated);
    }
    public void delete(Long id){
        taskRepository.deleteById(id);
    }
}
