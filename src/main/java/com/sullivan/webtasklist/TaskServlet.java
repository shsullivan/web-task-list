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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        var tasks = taskService.findAllTasks();
        request.setAttribute("tasks", tasks);
        request.getRequestDispatcher("/WEB-INF/views/tasks.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect(request.getContextPath() + "/tasks");
            return;
        }

        switch (action) {
            case "add":
                handleAdd(request);
                response.sendRedirect(request.getContextPath() + "/tasks");
                break;
            case "delete":
                handleDelete(request);
                response.sendRedirect(request.getContextPath() + "/tasks");
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void handleAdd(HttpServletRequest request) {

        String description = request.getParameter("description");
        if (description != null && !description.isBlank()) {
            taskService.addTask(description.trim());
        }
    }
    private void handleDelete(HttpServletRequest request) {

        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isBlank()) {
            Integer id = Integer.parseInt(idStr);
            taskService.deleteTaskById(id);
        }
    }
}