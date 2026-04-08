package Assigments;

public class Main {
    public static void main(String[] args){
        FullTimeEmployee emp1 = new FullTimeEmployee(1,1000);
        PartTimeEmployee emp2 = new PartTimeEmployee(2,2000);

        System.out.println("Full Time Employee");
        System.out.println("Salary: "+ emp1.calculateSalary());
        System.out.println("Tax: "+ emp1.calculateTax());
        System.out.println("Bonus: "+ emp1.calculateBonus());


        System.out.println("\nPart Time Employee");
        System.out.println("Salary: "+ emp2.calculateSalary());
        System.out.println("Bonus: "+ emp2.calculateBonus());


    }
}
