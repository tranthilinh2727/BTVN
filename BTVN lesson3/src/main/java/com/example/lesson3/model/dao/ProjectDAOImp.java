package com.example.lesson3.model.dao;

import com.example.lesson3.model.entity.Project;
import com.example.lesson3.util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAOImp implements ProjectDAO {
    @Override
    public List<Project> findAll() {
        Connection connection = null;
        CallableStatement callableStatement = null;
        List<Project> projects = new ArrayList<>();
        try {
            connection = ConnectionDB.openConnection();
            callableStatement = connection.prepareCall("{call find_all()}");
            ResultSet resultSet = callableStatement.executeQuery();
            while (resultSet.next()){
                Project project = new Project();
                project.setId(resultSet.getInt("id"));
                project.setName(resultSet.getString("name"));
                project.setDescription(resultSet.getString("description"));
                project.setImage(resultSet.getString("image"));
                projects.add(project);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            // goi phuong thuc dong ket noi
        }
        return projects;
    }


    @Override
    public boolean create(Project project) {
        // TODO: viết thêm procedure create_project trong DB thì mới chạy được
        return false;
    }

    @Override
    public boolean update(Project project) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public Project findById(int id) {
        return null;
    }
}
