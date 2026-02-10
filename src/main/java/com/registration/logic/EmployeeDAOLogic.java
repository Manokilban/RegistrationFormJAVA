 package com.registration.logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import registration_JEE.dao.EmployeeDAO;
import registration_JEE.model.Employee;

public class EmployeeDAOLogic implements EmployeeDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/register";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Kilban#20031";

    private static final String INSERT_EMPLOYEE =
        "INSERT INTO employee (name,email,address,phonenumber,age) VALUES (?,?,?,?,?)";

    @Override
    public void addEmployee(Employee employee) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection =
                DriverManager.getConnection(URL, USERNAME, PASSWORD);

            PreparedStatement pstmt =
                connection.prepareStatement(INSERT_EMPLOYEE);

            pstmt.setString(1, employee.getName());
            pstmt.setString(2, employee.getEmail());
            pstmt.setString(3, employee.getAddress());
            pstmt.setString(4, employee.getPhoneNumber());
            pstmt.setInt(5, employee.getAge());

            int res = pstmt.executeUpdate();
            System.out.println("Rows inserted: " + res);

            pstmt.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}