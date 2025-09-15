package LectureNote.Methods;

public class Example01 {

    public void CalculateAge(){
        System.out.println("CalculateAge");
    }

    public void FindName(){
        System.out.println("FindName");
    }

    public static int GetAge()
    {
        System.out.println("GetAge");
        return 1;
    }
    public static String GetName()
    {
        System.out.println("GetName");
        return "Ayush";
    }

    public static void main(String[] args)
    {
        System.out.println("This is the Main Method");
        GetName();
        GetAge();
    }
}
