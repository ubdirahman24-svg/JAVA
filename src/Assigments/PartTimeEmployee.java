package Assigments;

public class PartTimeEmployee extends Employee implements BonusEligible{
    public PartTimeEmployee(int employeeId, double salary){
        super(employeeId, salary);
    }

    @Override
    public double calculateSalary() {
        return salary;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.1;
    }
}
