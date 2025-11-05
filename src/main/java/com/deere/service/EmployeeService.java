package com.deere.service;

import com.deere.dto.Employee;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees() throws SQLException;
}
