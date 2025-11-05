package com.deere.repository;

import com.deere.dto.Employee;
import com.deere.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepositoryImpl implements EmployeeRepository {

    @Override
    public List<Employee> getAllEmployees() throws SQLException {

        // query
        String sql = "select * from employees";

        // var -employeeList
        List<Employee> employeeList = new ArrayList<>(); //1230

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            // Create Connection
            connection = ConnectionFactory.createConnectionToMySql();
            //Prepare the statement
            preparedStatement = connection.prepareStatement(sql);
            // execute Query
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Employee employee = new Employee(); //102

                employee.setEmployeeNumber(resultSet.getInt("employeeNumber"));     //employeeNumber
                employee.setLastName(resultSet.getString("lastName"));      //lastName
                employee.setFirstName(resultSet.getString("firstName"));    //firstName
                employee.setExtension(resultSet.getString("extension"));    //extension
                employee.setEmail(resultSet.getString("email"));            //email
                employee.setOfficeCode(resultSet.getString("officeCode"));            //officeCode
                employee.setReportsTo(resultSet.getInt("reportsTo"));            //reportsTo
                employee.setJobTitle(resultSet.getString("jobTitle"));      //jobTitle


                employeeList.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } finally {

            if (connection != null) {
                connection.close();
            }
            if (preparedStatement != null) {
                preparedStatement.close();
            }
            if (resultSet != null) {
                resultSet.close();
            }
        }

        return employeeList;

    }

}
