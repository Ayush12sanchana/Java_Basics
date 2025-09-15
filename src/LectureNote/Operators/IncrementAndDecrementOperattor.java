package LectureNote.Operators;

public class IncrementAndDecrementOperattor {

    public static void main(String[] args) {
        int x = 5;

        // Postfix increment operator (x++)
        x = x +1;
        x++;
        x = x - 1;
        x--;
        int result1 = x++; // Assigns the current value of x to result1, then increments x
        System.out.println("Postfix increment: result1 = " + result1 + ", x = " + x);

        // Prefix increment operator (++x)
        int result2 = ++x; // Increments x first, then assigns the updated value to result2
        System.out.println("Prefix increment: result2 = " + result2 + ", x = " + x);

        // Postfix decrement operator (x--)
        int result3 = x--; // Assigns the current value of x to result3, then decrements x
        System.out.println("Postfix decrement: result3 = " + result3 + ", x = " + x);

        // Prefix decrement operator (--x)
        int result4 = --x; // Decrements x first, then assigns the updated value to result4
        System.out.println("Prefix decrement: result4 = " + result4 + ", x = " + x);
    }

}
