package OOPPractice.ObjectHandeling.EX2;

public class Main {

    public static void main(String[] args){
        Car CHR = new Car();
        CHR.maxSpeed = 150;
        CHR.drive();

        System.out.println("-----------------------------");

        Car CRV = new Car();
        CRV.maxSpeed = 180;
        CRV.drive();
    }
}
