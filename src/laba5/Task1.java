package laba5;

public class Task1 {
    // 1. Закрытое (private) символьное поле
    private char symbol;

    // 2. Открытый метод для присвоения значения полю
    public void setSymbol(char s) {
        this.symbol = s;
    }

    // 3. Открытый метод, возвращающий код символа
    public int getCode() {
        return (int) this.symbol; // Приводим char к int (получаем код по таблице ASCII/Unicode)
    }

    // 4. Открытый метод, который выводит символ и его код
    public void printInfo() {
        System.out.println("Символ: " + this.symbol + ", Код: " + (int) this.symbol);
    }
}
