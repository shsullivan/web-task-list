package com.sullivan.webtasklist.listener;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class TaskContextListener implements ServletContextListener {

    private EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent event) {
        System.out.println("Initializing EMF");
        emf = Persistence.createEntityManagerFactory("myPersistenceUnit");

        ServletContext servletContext = event.getServletContext();
        servletContext.setAttribute("emf", emf);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        if (emf != null &&  emf.isOpen()) {
            emf.close();
        }
        System.out.println("EMF Closed");
    }
}
