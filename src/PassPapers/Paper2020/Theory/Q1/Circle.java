package PassPapers.Paper2020.Theory.Q1;

public class Circle {

    protected double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}
