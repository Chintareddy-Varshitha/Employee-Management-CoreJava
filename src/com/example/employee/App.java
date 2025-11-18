package com.example.employee;

import com.example.employee.dao.EmployeeDAO;
import com.example.employee.model.Employee;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        dao.createTableIfNotExists();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add Employee\n2. List Employees\n3. Update Employee\n4. Delete Employee\n5. Exit");
            System.out.print("Choose: ");
            String input = sc.nextLine();
            if (input.equals("1")) {
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Dept: "); String dept = sc.nextLine();
                System.out.print("Salary: "); double sal = Double.parseDouble(sc.nextLine());
                dao.addEmployee(name, dept, sal);
                System.out.println("Added.");
            } else if (input.equals("2")) {
                List<Employee> list = dao.list();
                list.forEach(System.out::println);
            } else if (input.equals("3")) {
                System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Dept: "); String dept = sc.nextLine();
                System.out.print("Salary: "); double sal = Double.parseDouble(sc.nextLine());
                boolean ok = dao.update(id, name, dept, sal);
                System.out.println(ok ? "Updated." : "ID not found.");
            } else if (input.equals("4")) {
                System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
                boolean ok = dao.delete(id);
                System.out.println(ok ? "Deleted." : "ID not found.");
            } else break;
        }
        sc.close();
    }
}
