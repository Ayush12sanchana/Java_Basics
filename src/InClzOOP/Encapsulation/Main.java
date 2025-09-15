package InClzOOP.Encapsulation;

public class Main {

    public static void main(String[] args) {
        StudentDetails sd = new StudentDetails();
        sd.setID(0001);
        sd.setName("Ayush");
        sd.setAge(26);
        sd.setMail("ayushsanchana@gmail.com");

        System.out.println("-----------------------------");
        System.out.println("----Display Entered Data----");
        System.out.println("-----------------------------");
        System.out.println(sd.getID());
        System.out.println(sd.getName());
        System.out.println(sd.getAge());
        System.out.println(sd.getMail());
    }
}