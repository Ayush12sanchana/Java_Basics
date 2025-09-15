package LectureNote.Operators;

public class BooleanOperators {

    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;


        System.out.println("!a: " + (!a));
        System.out.println("!b: " + (!b));

        // Logical AND (&&)
        System.out.println("a && b: " + (a && b)); // Output: false (true only if both a and b are true)

        // Logical OR (||)
        System.out.println("a || b: " + (a || b)); // Output: true (true if either a or b is true)

        // Exclusive OR (XOR)
        System.out.println("a XOR b: " + (a ^ b)); // Output: true (true only if either a or b is true, but not both)
    }

}
