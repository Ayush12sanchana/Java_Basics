package OOPPractice.Overriding;

public class EmployeeTest {

    public static void main(String[] args){

        System.out.println("------------------------------------------------------");
        System.out.println("Full-Time Employees");
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee(80000,20000);
        fullTimeEmployee.calculateSalary();

        System.out.println("------------------------------------------------------");
        System.out.println("Part-Time Employees");
        PartTimeEmployee partTimeEmployee = new PartTimeEmployee(1000,30);
        partTimeEmployee.calculateSalary();
    }
}
