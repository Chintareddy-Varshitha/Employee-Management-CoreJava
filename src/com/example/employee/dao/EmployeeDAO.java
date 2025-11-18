package com.example.employee.dao;

import com.example.employee.Config;
import com.example.employee.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(Config.URL, Config.USER, Config.PASS);
    }

    public void createTableIfNotExists() {
        String sql = """
        CREATE TABLE IF NOT EXISTS employees (
            id INT PRIMARY KEY AUTO_INCREMENT,
            name VARCHAR(200),
            department VARCHAR(100),
            salary DOUBLE
        )
        """;
        try (Connection c = getConn(); Statement s = c.createStatement()) {
            s.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addEmployee(String name, String dept, double salary) {
        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        try (Connection c = getConn(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name);
            p.setString(2, dept);
            p.setDouble(3, salary);
            p.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Employee> list() {
        List<Employee> res = new ArrayList<>();
        String sql = "SELECT id, name, department, salary FROM employees";
        try (Connection c = getConn(); Statement s = c.createStatement(); ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                res.add(new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("department"), rs.getDouble("salary")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    public boolean update(int id, String name, String dept, double salary) {
        String sql = "UPDATE employees SET name=?, department=?, salary=? WHERE id=?";
        try (Connection c = getConn(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name); p.setString(2, dept); p.setDouble(3, salary); p.setInt(4, id);
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection c = getConn(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
