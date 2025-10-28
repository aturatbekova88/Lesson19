public class Circle {

    static final double  PI = 3.14159;
    private double  radius;

    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

     static double area(double radius) {
        return PI * (radius * radius);
    }

    static double circumference(double radius) {
        return PI * 2 * radius;
    }

    @Override
    public String toString() {
        return "  Circle" +
                "\nradius: " + radius +
                " см \narea: " + area(radius) +
                " см \ncircumference: " + circumference(radius) + " см";
    }
}
