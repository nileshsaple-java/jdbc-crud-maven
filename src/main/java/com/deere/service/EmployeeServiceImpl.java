package com.deere.service;

import com.deere.dto.Employee;
import com.deere.repository.EmployeeRepository;
import com.deere.repository.EmployeeRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{

    EmployeeRepository employeeRepository = new EmployeeRepositoryImpl();


    @Override
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> employeesList = employeeRepository.getAllEmployees(); //1230
        //Business logic
        //-----
        //----
        return employeesList;
    }

}
