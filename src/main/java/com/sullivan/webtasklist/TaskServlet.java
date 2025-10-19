package com.sullivan.webtasklist;

import java.io.*;

import com.sullivan.webtasklist.service.TaskService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "taskServlet", value = "/tasks")
public class TaskServlet extends HttpServlet {

    private TaskService taskService;

    @Override
    public void init() throws ServletException {
        EntityManagerFactory emf = (EntityManagerFactory) getServletContext().getAttribute("emf");

        if (emf == null) {
            throw new ServletException("EntityManagerFactory not initialized");
        }

        taskService = new TaskService(emf);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException
    {
        var tasks = taskService.findAllTasks();
    }
}