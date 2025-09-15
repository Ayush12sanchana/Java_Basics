package Inheritance;

public class ChildMath extends CalMath{
    public static void main(String [] args)
    {
        CalMath calMath = new ChildMath();
        double result;
        result = calMath.getpower(2,6);
        System.out.println("Result is : " + result);
    }
}
