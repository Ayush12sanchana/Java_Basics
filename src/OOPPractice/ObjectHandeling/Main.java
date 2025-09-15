package OOPPractice.ObjectHandeling;

public class Main {

    public static void main(String[] args){

        Phone iPhone1 = new Phone();
        iPhone1.width = 10.5;
        iPhone1.color = "Gold";
        iPhone1.call();
        iPhone1.message();
        iPhone1.dataSave();

        Phone iPhone2 = new Phone();
        iPhone1.width = 12.5;
        iPhone1.color = "Black";
        iPhone1.call();
        iPhone1.message();
        iPhone1.dataSave();

    }
}
