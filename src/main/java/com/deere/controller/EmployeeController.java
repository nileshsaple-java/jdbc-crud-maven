package com.deere.controller;

import com.deere.dto.Employee;
import com.deere.service.EmployeeService;
import com.deere.service.EmployeeServiceImpl;

import java.sql.SQLException;
import java.util.List;

public class EmployeeController {
    EmployeeService employeeService = new EmployeeServiceImpl();

    public void displayAllEmployee(){
        try {

            List<Employee> employeesList = employeeService.getAllEmployees(); //1230

            //print
            for (Employee emp : employeesList){
                System.out.println(emp);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        EmployeeController employeeController = new EmployeeController();

        employeeController.displayAllEmployee();
    }




}
