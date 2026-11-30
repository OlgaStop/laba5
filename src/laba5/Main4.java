package laba5;

public class Main4 {
    public static void main(String[] args) {
        Task4 obj1 = new Task4('B', 50);
        obj1.printInfo(); // Символ: B, Число: 50

        Task4 obj2 = new Task4(65.1267);
        obj2.printInfo(); // Символ: A (код 65), Число: 12
    }
}
