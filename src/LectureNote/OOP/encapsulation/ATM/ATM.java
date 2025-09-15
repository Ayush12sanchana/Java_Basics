package LectureNote.OOP.encapsulation.ATM;

public class ATM {
    private double balance;
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        balance = balance + amount;
    }
    public void withdraw(double amount) {
        if(amount < balance){
            balance = balance - amount;
        }
    }
}
