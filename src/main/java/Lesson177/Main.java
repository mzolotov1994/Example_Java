package Lesson177;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Shape circle = new Circle(5.5); //Переменная circle содержит name:"Круг" и radius:5.5
System.out.println("Площадь круга " + circle.calculateArea()); //посчитали площадь для объекта Circle, который лежит в переменной circle
Shape rectangle = new Rectangle(4,5);
System.out.println("Площадь прямоугольника " + rectangle.calculateArea());
}
    }

