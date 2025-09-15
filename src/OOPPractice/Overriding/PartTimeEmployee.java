package OOPPractice.Overriding;

public class PartTimeEmployee extends Employee{

    private double hourlyRate;
    private double hoursWorked;

    public PartTimeEmployee(double hourlyRate, double hoursWorked){
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary(){
        double totSalary = hourlyRate * hoursWorked;
        System.out.println("Part time employee Salary is : Rs: " + totSalary);
        return totSalary;
    }

}
