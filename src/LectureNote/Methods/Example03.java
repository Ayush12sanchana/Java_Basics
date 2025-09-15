package LectureNote.Methods;

public class Example03 {

    public static int AddNo(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static int AddNo(int a, int b, int c) {
        int sum = a + b + c;
        return sum;
    }

    public static void main(String[] args)
    {
       int result1 =  AddNo(20,30);
        System.out.println(result1);

        int result2= AddNo(10,20,30);
        System.out.println(result2);
    }
}
