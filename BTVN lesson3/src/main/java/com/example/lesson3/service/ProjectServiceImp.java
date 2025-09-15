package com.example.lesson3.service;

import com.example.lesson3.model.dao.ProjectDAO;
import com.example.lesson3.model.dao.ProjectDAOImp;
import com.example.lesson3.model.entity.Project;

import java.util.List;

public class ProjectServiceImp implements ProjectService {
    private final ProjectDAO projectDAO;

    public ProjectServiceImp() {
        this.projectDAO = new ProjectDAOImp();
    }

    @Override
    public List<Project> findAll() {
        return projectDAO.findAll(); //
    }

    @Override
    public boolean create(Project project) {
        return projectDAO.create(project);
    }

    @Override
    public boolean update(Project project) {
        return projectDAO.update(project);
    }

    @Override
    public boolean delete(int id) {
        return projectDAO.delete(id);
    }

    @Override
    public Project findById(int id) {
        return projectDAO.findById(id);
    }
}
