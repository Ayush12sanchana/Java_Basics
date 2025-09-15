package LectureNote.OOP.encapsulation.Assignment;

public class Main {
    public static void main(String[] args)
    {
        Car c1 = new Car();
        c1.setModel("BMW");
        c1.setMake("320 i");
        c1.setYear(2006);
        c1.setMilage(142000);

        Car c2 = new Car();
        c2.setModel("TOYOTA");
        c2.setMake("Axio");
        c2.setYear(2015);
        c2.setMilage(156000);

        System.out.println("----------------------");
        System.out.println("Vehicle Model : " + c1.getModel());
        System.out.println("Vehicle Type : " + c1.getMake());
        System.out.println("Vehicle Year : " + c1.getYear());
        System.out.println("Vehicle Year : " + c1.getMilage());
        System.out.println();
        System.out.println("----------------------");
        System.out.println("Vehicle Model : " + c2.getModel());
        System.out.println("Vehicle Type : " + c2.getMake());
        System.out.println("Vehicle Year : " + c2.getYear());
        System.out.println("Vehicle Year : " + c2.getMilage());
    }
}
