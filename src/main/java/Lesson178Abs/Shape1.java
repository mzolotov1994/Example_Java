package Lesson178Abs;

public abstract class Shape1 {
    protected String color;

    public Shape1(String color) {
        this.color = color;
    }

    public abstract double calculateArea();

    public abstract double calculateGip();

    public abstract double calculatePerimetr();

    public abstract String getColor();
}