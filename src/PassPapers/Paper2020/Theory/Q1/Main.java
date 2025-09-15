package PassPapers.Paper2020.Theory.Q1;

public class Main {

    public static void main(String[] args) {
        double radius = 3.0;
        double height = 5.0;

        Cylinder cylinder = new Cylinder(radius, height);

        System.out.println("Height of Cylinder: " + cylinder.getHeight());

        System.out.println("Area of Cylinder: " + cylinder.getArea());
    }
}
