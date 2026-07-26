package Armstrong_Number;

class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Manager extends Employee {
    double bonus;

    public Manager(String name, double salary, double bonus) {
        super(name, salary); // Sending variables to parent constructor
        this.bonus = bonus;
    }

    public void calculateTotalSalary() {
        double totalSalary = salary + bonus;
        System.out.println("Manager: " + name);
        System.out.println("Base Salary: ₹" + salary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Total Consolidated Salary: ₹" + totalSalary);
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        Manager mgr = new Manager("Amit Sharma", 60000, 15000);
        mgr.calculateTotalSalary();
    }
}

