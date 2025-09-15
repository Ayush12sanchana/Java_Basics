package PassPapers.Paper2021.Theory.Q5;

public class Second_Question {

    public static void main(String[] args)
    {
        int d = 0,a;
        {
            try {
                a = 45 / d;
                System.out.println("It works ***");
            } catch (ArithmeticException e) {
                System.out.println("Its over !!!!! ");
            }
        }

    }
}
