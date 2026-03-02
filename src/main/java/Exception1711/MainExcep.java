package Exception1711;

import java.io.File; //Импорт класса позволяющего работать с файлами
import java.io.FileNotFoundException; //Класс исключения
import java.io.FileReader; //Класс позволяющий читать файлы
import java.io.IOException; //Класс исключения

public class MainExcep {
    public static void main(String[] args) {

        //Пример неконтролируемого исключения (потому что мы не знаем каким может быть "a")
        int a = 0;

        try {
            int result = 10 / a; //Это вызовет ArithmeticExcecption
        }
        catch (ArithmeticException e) { //ArithmeticException это стандартное исключение
            System.err.println("Произошла ошибка деления на 0 " + e.getMessage()); //getMessage берется уже из готового класса
        }

       //Пример выхода за пределы массива. При выполнении получим ошибку ArrayIndexOutOfBoundsException
        //int[] b = {1, 2};
       //int z = b[3];

        //throw new Exception("Описание ошибки"); - инициализация нового Exception

        FileReader reader = null; //Переменная для чтения файла
        try{
           File file = new File("Несуществующий файл .txt"); //Создаем объект файлаи кладем его в переменную
           reader = new FileReader(file); //Это вызовет FileNotFoundException, тк пытаемся открыть несуществующий файл
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден " + e.getMessage());
        } finally {                                 //Код который выполнится всегда
            if (reader!=null){
                try{
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Ошибка при закрытии файла" + e.getMessage());
                }
                }
            }
        }



        }


