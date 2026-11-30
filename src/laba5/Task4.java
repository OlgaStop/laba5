package laba5;

public class Task4 {
    private char symbol;
    private int number;

    // Конструктор с двумя аргументами
    public Task4(char s, int n) {
        this.symbol = s;
        this.number = n;
    }

    // Конструктор с одним аргументом типа double
    public Task4(double value) {
        // 1. Целая часть - это код символа
        int intPart = (int) value;
        this.symbol = (char) intPart;

        // 2. Дробная часть - это целое число (первые 2 цифры)
        // Умножаем на 100, берем остаток от деления на 100 и приводим к int
        // Пример: 65.1267 -> *100 = 6512.67 -> %100 = 12.67 -> int = 12
        this.number = (int) ((value * 100) % 100);
    }

    // Метод для вывода
    public void printInfo() {
        System.out.println("Символ: " + symbol + ", Число: " + number);
    }
}
