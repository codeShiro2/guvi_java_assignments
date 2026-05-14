import java.util.Scanner;

public class GuviAssignmentOOPS {
    public static void main(String[] args) {

        //question no 1
        Person p = new Person("alfred", 20);

        p.display();
        //question no 2
        Scanner sc = new Scanner(System.in);

        Product[] arr = new Product[3];

        // Accept product details
        for(int i = 0; i < arr.length; i++) {

            System.out.println("Enter pid, price and quantity:");

            int pid = sc.nextInt();
            double price = sc.nextDouble();
            int quantity = sc.nextInt();

            arr[i] = new Product(pid, price, quantity);
        }

        // Find product with highest price
        double max = arr[0].price;
        int maxPid = arr[0].pid;

        for(int i = 1; i < arr.length; i++) {

            if(arr[i].price > max) {
                max = arr[i].price;
                maxPid = arr[i].pid;
            }
        }

        System.out.println("Pid with highest price: " + maxPid);

        // Total amount spent
        System.out.println("Total Amount: " + totalAmount(arr));

        //question no 3
        Account a1 = new Account(5000);

        a1.deposit(2000);
        a1.withdraw(1500);

        a1.displayBalance();

        //question no 4
        Employee e1 = new Employee("Arun", 25, 101, 50000);

        e1.display();
    }

    static double totalAmount(Product arr[]) {

        double total = 0;

        for(Product p : arr) {
            total += p.price * p.quantity;
        }

        return total;
    }

}

class Person {

    String name;
    int age = 18;

    // Parameterized Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {

    int employeeID;
    double salary;

    // Constructor using super keyword
    Employee(String name, int age, int employeeID, double salary) {

        super(name, age);

        this.employeeID = employeeID;
        this.salary = salary;
    }

    // Display method
    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Salary: " + salary);
    }
}
class Product {

    int pid;
    double price;
    int quantity;

    // Parameterized Constructor
    Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }
}

class Account {

    double balance;

    // No argument constructor
    Account() {
        balance = 0;
    }

    // Parameterized constructor
    Account(double balance) {
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited.");
    }

    // Withdraw method
    void withdraw(double amount) {

        if(amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn.");
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // Display balance
    void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}