import java.util.Scanner;

// Interface
interface Taxable {

    double salesTax = 0.07;
    double incomeTax = 0.105;

    void calcTax();
}

// Employee Class
class EmployeeClass implements Taxable {

    int empId;
    String name;
    double salary;

    EmployeeClass(int empId, String name, double salary) {

        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    // Calculate Income Tax
    public void calcTax() {

        double tax = salary * incomeTax;

        System.out.println("Income Tax = " + tax);
    }
}

// Product Class
class ProductClass implements Taxable {

    int pid;
    double price;
    int quantity;

    ProductClass(int pid, double price, int quantity) {

        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }

    // Calculate Sales Tax
    public void calcTax() {

        double tax = price * salesTax;

        System.out.println("Sales Tax = " + tax);
    }
}

// Main Class
public class GuviAssignmentOOPSProgramming {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Employee Input
        System.out.println("Enter Employee Details");

        System.out.print("Employee ID: ");
        int empId = sc.nextInt();

        sc.nextLine();

        System.out.print("Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();

        EmployeeClass emp = new EmployeeClass(empId, name, salary);

        // Product Input
        System.out.println("\nEnter Product Details");

        System.out.print("Product ID: ");
        int pid = sc.nextInt();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        ProductClass p = new ProductClass(pid, price, quantity);

        // Display Tax
        System.out.println("\n--- Tax Details ---");

        emp.calcTax();

        p.calcTax();
    }
}
