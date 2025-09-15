package LectureNote.OOP.inheritance.INCLZ;

public class Main {
    public static void main(String[] args) {

        Manager m1 = new Manager();
        m1.name= "Sujith";
        m1.department= "SWMS";
        m1.empID="1231231231";
        m1.salary=1000000;

        TechLead t1 = new TechLead();
        t1.name= "Sujith";
        t1.podID= "Q/A";
        t1.empID="1231231231";
        t1.salary=1000000;

        System.out.println("------------------");
        m1.printEmployeeDetails();
        m1.printDepartmentDetails();
        System.out.println();
        System.out.println("------------------");
        t1.printEmployeeDetails();
        t1.diplayPodID();
}
}
