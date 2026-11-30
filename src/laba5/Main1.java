package laba5;

public class Main1 {
    public static void main(String[] args) {
        Task1 obj = new Task1(); // Создаем объект
        obj.setSymbol('A');      // Присваиваем символ 'A'

        System.out.println("Код символа: " + obj.getCode()); // Проверяем метод получения кода
        obj.printInfo();         // Проверяем метод вывода
    }
}
