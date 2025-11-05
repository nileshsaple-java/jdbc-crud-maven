package com.deere.repository;

import com.deere.dto.Employee;
import java.sql.SQLException;
import java.util.List;

public interface EmployeeRepository {
    List<Employee> getAllEmployees() throws SQLException;



}
