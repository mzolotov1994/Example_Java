package Lesson178Int;

public class TriangleInt implements ColorInt, ShapeInt { //Класс может наследовать несколько интерфейсов
       String color;
       double sideA;
       double sideB;

    public TriangleInt(String color, double sideA, double sideB) {
        this.color = color;
        this.sideA = sideA;
        this.sideB = sideB;
    }

    @Override
   public String getColor() {return color;};

      @Override
    public double calculateArea() {return 0.5 * sideA * sideB;};

      @Override
    public double calculateGip() {return Math.sqrt(sideA * sideA + sideB * sideB);};

      @Override
    public double calculatePerimetr() { return sideA + sideB + calculateGip(); }

}
