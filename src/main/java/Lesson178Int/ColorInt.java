package Lesson178Int;

public interface ColorInt {
    String a = "Я интерфейс";
    String getColor();
    default void print() {System.out.println(a);};
}
