package Lesson178Abs;

public class Main1 {
    public static void main(String[] args) {
        Shape1 triangle = new Triangle(3.5, 4.3); //Создали объект и положили его в переменную
        System.out.println("Площадь этого " + triangle.getColor() +
                " треугольника " + triangle.calculateArea() + ", а периметр " + triangle.calculatePerimetr()); //Выполнили методы для созданного объекта
    }
}