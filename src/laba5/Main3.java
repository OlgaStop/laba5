package laba5;

public class Main3 {
    public static void main(String[] args) {
        Task3 obj1 = new Task3();
        Task3 obj2 = new Task3(10);
        Task3 obj3 = new Task3(20, 30);

        obj1.printInfo(); // Выведет: 0, 0
        obj2.printInfo(); // Выведет: 10, 0
        obj3.printInfo(); // Выведет: 20, 30
    }
}
