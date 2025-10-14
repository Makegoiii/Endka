package com.example.rpo.service;

import com.example.rpo.dto.ProjectDTO;
import com.example.rpo.mapper.ProjectMapper;
import com.example.rpo.model.Project;
import com.example.rpo.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final ProjectMapper projectMapper;
    private final ProjectRepository projectRepository;

    public ProjectDTO create(ProjectDTO projectDTO){
        Project project = projectMapper.toEntity(projectDTO);
        Project saved = projectRepository.save(project);

        return projectMapper.toDto(saved);
    }

    public List<ProjectDTO> getAll(){
        return projectMapper.toDtoList(projectRepository.findAll());
    }

    public ProjectDTO getById(Long id){
        return projectMapper.toDto(projectRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No platform with this id" + id)));
    }

    public ProjectDTO update(Long id, ProjectDTO platformDTO){
        Project existing = projectRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No platform with this id" + id));

        existing.setName(platformDTO.getName());
        existing.setManufacturer(platformDTO.getManufacturer());
        Project updated = projectRepository.save(existing);

        return projectMapper.toDto(updated);
    }

    public void delete(Long id){
        projectRepository.deleteById(id);
    }
}
