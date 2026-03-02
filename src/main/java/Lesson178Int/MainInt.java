package Lesson178Int;

public class MainInt {
    public static void main(String[] args) {
        TriangleInt triangle = new TriangleInt("синего", 4, 3);
        System.out.println("Площадь этого " + triangle.getColor() + " треугольника " + triangle.calculateArea() +
                " ,а периметр " + triangle.calculatePerimetr());
        triangle.print();
    }
}

