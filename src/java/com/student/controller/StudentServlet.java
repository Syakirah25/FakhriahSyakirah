package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Note: If using Tomcat 10+, NetBeans uses jakarta.servlet.* instead of javax.servlet.*

@WebServlet(name = "StudentServlet", urlPatterns = {"/students"})
public class StudentServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1. Get student list from DAO (Model/Database)
            List<Student> listStudents = studentDAO.getAllStudents();

            // 2. Store the list inside the request object
            request.setAttribute("studentList", listStudents);

            // 3. Forward the request to the View (list-students.jsp)
            request.getRequestDispatcher("/list-students.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Database error while fetching students", e);
        }
    }
}