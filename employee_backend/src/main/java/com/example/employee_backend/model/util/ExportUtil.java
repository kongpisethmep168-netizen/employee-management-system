package com.example.ems.util;

import com.example.ems.model.Employee;
import jakarta.servlet.http.HttpServletResponse;

import java.io.PrintWriter;
import java.util.List;

public class ExportUtil {

    public static void exportToCSV(List<Employee> employees,
                                   HttpServletResponse response) throws Exception {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=employees.csv");

        PrintWriter writer = response.getWriter();

        // Header
        writer.println("ID,First Name,Last Name,Email,Department,Position");

        // Data
        for (Employee emp : employees) {
            writer.println(
                    emp.getId() + "," +
                            emp.getFirstName() + "," +
                            emp.getLastName() + "," +
                            emp.getEmail() + "," +
                            emp.getDepartment().getName() + "," +
                            emp.getPosition().getTitle()
            );
        }

        writer.flush();
        writer.close();
    }
}