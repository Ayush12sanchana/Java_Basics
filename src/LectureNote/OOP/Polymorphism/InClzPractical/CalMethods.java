package LectureNote.OOP.Polymorphism.InClzPractical;

public class CalMethods {

    public int add(int num1, int num2){
        return num1+num2;
    }
    public int add(int num1, int num2, int num3){
        return num1+num2+num3;
    }
    public int add(int num1, int num2, int num3, int num4){
        return num1+num2+num3+num4;
    }

    public int  sub(int num1, int num2){
        return  num1 - num2;
    }

    public double mul(double num1, double num2){
        return num1*num2;
    }
    public double div(double num1, double num2){
        return num1/num2;
    }
}
