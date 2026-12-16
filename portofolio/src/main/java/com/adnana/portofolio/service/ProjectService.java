package com.adnana.portofolio.service;

import com.adnana.portofolio.model.Project;
import com.adnana.portofolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository=projectRepository;
    }

    public List<Project> getProjects(){
        return projectRepository.findAll();
    }

}
