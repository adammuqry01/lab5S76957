package com.lab.controller;

import com.lab.bean.Employee;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PayrollServlet", urlPatterns = {"/PayrollServlet"})
public class PayrollServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Employee> list = new ArrayList<>();
        
        list.add(createEmployee("E001", "Alice Tan", "IT", 4500.00));
        list.add(createEmployee("E002", "Bob Lee", "HR", 2800.00));
        list.add(createEmployee("E003", "Charlie S.", "Finance", 5000.00));
        list.add(createEmployee("E004", "Diana Rose", "Marketing", 2500.00));
        list.add(createEmployee("E005", "Edward Wong", "IT", 3200.00));

        request.setAttribute("employeeList", list);
        
        // Pastikan nama file ni sebiji macam dalam folder Web Pages
        request.getRequestDispatcher("payroll_view.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }

    private Employee createEmployee(String id, String name, String dept, double salary) {
        Employee e = new Employee();
        e.setEmpId(id);
        e.setName(name);
        e.setDepartment(dept);
        e.setBasicSalary(salary);
        return e;
    }
}