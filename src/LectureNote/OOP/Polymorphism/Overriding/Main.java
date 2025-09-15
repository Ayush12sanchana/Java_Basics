package LectureNote.OOP.Polymorphism.Overriding;

public class Main {
    public static void main(String []args){

        Employee emp1 = new FullTime(100000,20000);
        System.out.println(emp1.calculateSalary());

        Employee emp2 = new PartTimeEmployee(1000,45);
        System.out.println(emp2.calculateSalary());
     }
}
