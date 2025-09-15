package OOPPractice.ObjectHandeling.EX3;

import OOPPractice.ObjectHandeling.EX2.Car;

public class Main {
    public static void main(String[] args) {

        Student st1 = new Student();
        st1.name = "Dhananjaya";
        st1.age = 25;
        st1.grade = "B+";
        st1.studentDetals();

        Student st2 = new Student();
        st2.name = "Kasuni";
        st2.age = 26;
        st2.grade = "A-";
        st2.studentDetals();
    }
}
