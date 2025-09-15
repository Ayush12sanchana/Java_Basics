package LectureNote.OOP.Polymorphism.InClzPractical;

public class Main {

    public static void main(String[] args){
        CalMethods calMethods = new CalMethods();
        System.out.println(calMethods.add(234,456,657));
        System.out.println(calMethods.mul(123,345));
        System.out.println(calMethods.sub(23,45));
        System.out.println(calMethods.div(23,3));
    }
}
