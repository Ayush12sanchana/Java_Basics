package LectureNote.Methods;

public class Example02 {

    public static String StudentName(String name, int age, String tp)
    {
        return name + "I'm from IT Department. I'm " + age + " years old ";
    }

    public static void main(String[] args)
    {
        String value = StudentName("Ayush Fernando ", 26, "0771866172");
        System.out.println(value);
    }

}
