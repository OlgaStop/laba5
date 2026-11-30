package laba5;

public class Task2 {
    // Два символьных поля
    private char char1;
    private char char2;

    // Конструктор для инициализации полей
    public Task2(char c1, char c2) {
        this.char1 = c1;
        this.char2 = c2;
    }

    // Метод без аргументов, который выводит символы между полями
    public void printRange() {
        // Определяем, какой символ меньше (по коду), чтобы всегда идти от меньшего к большему
        char start = (char1 < char2) ? char1 : char2;
        char end = (char1 > char2) ? char1 : char2;

        System.out.print("Символы от " + start + " до " + end + ": ");
        // Цикл от кода первого символа до кода второго включительно
        for (char c = start; c <= end; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}
