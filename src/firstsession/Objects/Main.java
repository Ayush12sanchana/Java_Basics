package firstsession.Objects;

public class Main {
    public static void main(String[] args){

        StudentDetails sd = new StudentDetails();
        sd.sAge = 10;
        sd.sName="Ayush";

        System.out.println("Student Name :: " + sd.sName);
        System.out.println("Student Age :: " + sd.sAge);
        sd.calAverage();
    }
}
