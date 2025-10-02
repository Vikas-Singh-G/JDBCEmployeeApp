package com.example;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Employee Management ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 : {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    Employee emp = new Employee(name, email, salary);
                    if (dao.addEmployee(emp)) System.out.println(" Employee added successfully!");
                    else System.out.println(" Failed to add employee.");
                }
                case 2: {
                    List<Employee> employees = dao.getAllEmployees();
                    System.out.println("\n--- Employee List ---");
                    for (Employee emp : employees) {
                        System.out.println(emp);
                    }
                }
                case 3: {
                    System.out.print("Enter Employee ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Employee emp = dao.getEmployeeById(id);
                    if (emp != null) {
                        System.out.print("Enter New Name (" + emp.getName() + "): ");
                        String name = sc.nextLine();
                        System.out.print("Enter New Email (" + emp.getEmail() + "): ");
                        String email = sc.nextLine();
                        System.out.print("Enter New Salary (" + emp.getSalary() + "): ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        emp.setName(name.isEmpty() ? emp.getName() : name);
                        emp.setEmail(email.isEmpty() ? emp.getEmail() : email);
                        emp.setSalary(salary > 0 ? salary : emp.getSalary());

                        if (dao.updateEmployee(emp)) System.out.println(" Employee updated!");
                        else System.out.println(" Update failed.");
                    } else {
                        System.out.println(" Employee not found.");
                    }
                }
                case 4: {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    if (dao.deleteEmployee(id)) System.out.println(" Employee deleted!");
                    else System.out.println(" Delete failed.");
                }
                case 5: {
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                }
                default : System.out.println(" Invalid option. Try again.");
            }
        }
    }
}
