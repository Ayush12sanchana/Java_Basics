package LectureNote.OOP.encapsulation.ATM;

public class Main {
    public static void main(String[] args) {
        ATM t1 = new ATM();
        t1.deposit(100000.0);
        System.out.println(t1.getBalance());
        t1.withdraw(500);
        System.out.println(t1.getBalance());
    }
}
