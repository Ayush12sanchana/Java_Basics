package PassPapers.Paper2020.Theory.Q1;

public class Cylinder extends Circle{

    private double height;

    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public double getArea() {
        return 2 * super.getArea() + 2 * Math.PI * radius * height;
    }
}
