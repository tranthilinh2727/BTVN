package com.example.lesson3.service;

import com.example.lesson3.model.entity.Project;

import java.util.List;

public interface ProjectService {
    List<Project> findAll();
    boolean create(Project project);
    boolean update(Project project);
    boolean delete(int id);
    Project findById(int id);
}
