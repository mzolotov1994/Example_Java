package Lesson177;
public class Rectangle extends Shape {

    private final double sidea;
    private final double sideb;

    public Rectangle(double sidea, double sideb) {
        super("Прямоугольник");
        this.sidea = sidea;
        this.sideb = sideb;
    }

    @Override
    public double calculateArea() {
        return sidea * sideb;
    }
}