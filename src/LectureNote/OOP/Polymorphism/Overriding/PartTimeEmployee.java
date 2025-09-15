package LectureNote.OOP.Polymorphism.Overriding;

public class PartTimeEmployee extends Employee{
    double h_rate;
    double h_worked;

    public PartTimeEmployee(double h_rate, double h_worked){
        this.h_rate=h_rate;
        this.h_worked=h_worked;
    }
    @Override
    public String calculateSalary() {
        double fullSalary = h_rate * h_worked;
        return "your Salary i :::  "+fullSalary;
    }
}
