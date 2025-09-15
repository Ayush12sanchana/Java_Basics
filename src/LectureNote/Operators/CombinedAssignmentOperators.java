package LectureNote.Operators;

public class CombinedAssignmentOperators {

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        a += b;
        System.out.println("a after addition: " + a);

        a -= b;
        System.out.println("a after subtraction: " + a);

        a *= b;
        System.out.println("a after multiplication: " + a);

        a /= b;
        System.out.println("a after division: " + a);

        a %= b;
        System.out.println("a after modulus: " + a);

    }
}
