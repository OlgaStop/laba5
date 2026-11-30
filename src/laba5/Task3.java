package laba5;

public class Task3 {
    private int a;
    private int b;

    // Конструктор без аргументов (по умолчанию поля = 0)
    public Task3() {
        this.a = 0;
        this.b = 0;
    }

    // Конструктор с одним аргументом (второе поле = 0)
    public Task3(int a) {
        this.a = a;
        this.b = 0;
    }

    // Конструктор с двумя аргументами
    public Task3(int a, int b) {
        this.a = a;
        this.b = b;
    }

    // Метод для вывода значений полей (для проверки)
    public void printInfo() {
        System.out.println("Поле A: " + a + ", Поле B: " + b);
    }
}
