package PaperDiscussion.Theory2020.Q1;

public class Circle{
     double radius;

    public double getRadius() {
        return radius;
    }

    Circle(double radius){
        this.radius = radius;
    }

    public double getArea(){
        return Math.PI * radius + radius;
    }
}
