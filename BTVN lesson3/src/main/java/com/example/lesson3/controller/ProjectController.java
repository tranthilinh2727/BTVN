package com.example.lesson3.controller;

import com.example.lesson3.model.entity.Project;
import com.example.lesson3.service.ProjectService;
import com.example.lesson3.service.ProjectServiceImp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProjectController", value = "/project")
public class ProjectController extends HttpServlet {
    private ProjectService projectService;

    @Override
    public void init() {
        // Servlet container sẽ gọi init() khi load servlet
        this.projectService = new ProjectServiceImp();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // lay action tren url sring query param
        String action = request.getParameter("action") !=null ? request.getParameter("action"): "all";
        String id = request.getParameter("id");
        System.out.println("ac"+action);

        if(action.equals("create")){
            // chuyen sang trang them moi
            request.getRequestDispatcher("views/add-project.jsp").forward(request,response);
        } else if (action.equals("update")) {
            // truy van de lay du lieu project can sua
            Project project = projectService.findById(Integer.parseInt(id));
            request.setAttribute("project",project);
            request.getRequestDispatcher("views/edit-project.jsp").forward(request,response);
            // thuc hien update
        } else if (action.equals("delete")){
            // thuc hien xoa
            System.out.println("xoa pro"+id);
            // goi den service de xoa
        } else if (action.equals("all")){
            getAllData(request,response);
        } else {
            // chuyen trang 404
        }


    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if(action.equals("create")){
            // B1 lay du lieu tu form va luu vao 1 doi tuong Project
            Project project = new Project();
            project.setName(request.getParameter("name"));
            project.setDescription(request.getParameter("description"));
            project.setImage(request.getParameter("image"));
            // thuc hien goi service de them moi
            if (projectService.create(project)){
                getAllData(request,response);
            }
        } else if(action.equals("update")){
            // B1 lay du lieu tu form va luu vao 1 doi tuong Project
            Project project = new Project();
            project.setId(Integer.parseInt(request.getParameter("id")));
            project.setName(request.getParameter("name"));
            project.setDescription(request.getParameter("description"));
            project.setImage(request.getParameter("image"));
            // thuc goi den service de update
        }


    }
    public void getAllData(HttpServletRequest request, HttpServletResponse response){
        // lay tat ca
        List<Project> projects = projectService.findAll();
        request.setAttribute("projects",projects);
        try {
            request.getRequestDispatcher("views/project.jsp").forward(request,response);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

