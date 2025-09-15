package LectureNote.OOP.Polymorphism.Overriding;

public class FullTime extends Employee{
    double baseSalary;
    double bonus;

    public FullTime(double baseSalary,double bonus){
        this.bonus = bonus;
        this.baseSalary =baseSalary;
    }
    @Override
    public String calculateSalary(){
        double sal = baseSalary + bonus;
        return "Salary is : " + sal;
    }
}
