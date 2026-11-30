package laba5;

public class Main6 {
    public static void main(String[] args) {
        Task6 obj = new Task6(10, 5);
        obj.printInfo(); // Max: 10, Min: 5

        obj.setValues(20); // Добавляем 20
        obj.printInfo(); // Max: 20, Min: 5

        obj.setValues(3, 15); // Добавляем 3 и 15
        obj.printInfo(); // Max: 20, Min: 3
    }
}
