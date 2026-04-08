package Assigments;

abstract class Employee {
    public int employeeId;
    public double salary;

    public Employee(int employeeId, double salary) {
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public abstract double calculateSalary();
}
