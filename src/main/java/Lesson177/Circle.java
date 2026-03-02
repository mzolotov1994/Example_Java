package Lesson177;

public class Circle extends Shape {
    public final static double pi = 3.141592653589793;

    private final double radius;

    public Circle(double radius) {
        super("Круг");                        //Вызывается конструктор родительского класса. Поле name инициализировано
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return pi * radius * radius;
    }
}