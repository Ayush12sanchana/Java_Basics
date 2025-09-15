package OOPPractice.Overriding;

public class FullTimeEmployee extends Employee{

    private double baseSalary;
    private double bonus;

    public FullTimeEmployee(double baseSalary, double bonus){
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary(){
        double totalSalary = baseSalary + bonus;
        System.out.println("Full time Employee Salary is :  Rs: " + totalSalary);
        return totalSalary;
    }
}
