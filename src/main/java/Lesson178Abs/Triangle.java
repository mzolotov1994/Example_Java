package Lesson178Abs;

//Подкласс прямоугольный треугольник
public class Triangle extends Shape1 {

    private final double cateta;
    private final double catetb;

    public Triangle(double cateta, double catetb){
        super("красного");
        this.cateta=cateta;
        this.catetb=catetb;
    }

    public double calculateArea() {return 0.5 * cateta * catetb;}
    public double calculateGip() {return Math.sqrt(cateta * cateta + catetb *catetb);};
    public double calculatePerimetr() { return cateta + catetb + calculateGip(); }
    public String getColor() { return super.color; };

}
