package com.student.controller;

import java.io.IOException;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class AddStudent extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name =
                request.getParameter("name");

        String email =
                request.getParameter("email");

        String city =
                request.getParameter("city");
        
        System.out.println("Servlet called");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);

        Student student =
                new Student(name, email, city);

        StudentDAO dao =
                new StudentDAO();

        boolean result =
                dao.addStudent(student);

        if (result) {

            response.sendRedirect("success.jsp");

        } else {

            response.sendRedirect("addStudent.jsp");
        }
        
    }
}