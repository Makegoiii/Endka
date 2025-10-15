package com.example.rpo.service;

import com.example.rpo.dto.ProjectDTO;
import java.util.List;

public interface ProjectService {
    void create(ProjectDTO projectDTO);
    List<ProjectDTO> getAll();
    ProjectDTO getById(Long id);
    void updateProject(Long id, ProjectDTO projectDTO);
    void delete(Long id);
}
