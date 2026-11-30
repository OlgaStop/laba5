package laba5;

public class Main5 {
    public static void main(String[] args) {
        Task5 obj = new Task5(150); // Передаем 150, но поле должно стать 100
        obj.checkValue(); // Выведет 100

        obj.setValue();   // Вызов без аргументов (станет 0)
        obj.checkValue(); // Выведет 0

        obj.setValue(50); // Вызов с аргументом
        obj.checkValue(); // Выведет 50
    }
}
