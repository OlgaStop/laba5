package laba5;
public class Task6 {
    private int max;
    private int min;

    // Конструктор с двумя аргументами
    public Task6(int a, int b) {
        setValues(a, b);
    }
    // Конструктор без аргументов (или с одним)
    public Task6(int a) {
        setValues(a);
    }

    // Метод с одним аргументом
    public void setValues(int a) {
        // Сравниваем текущее значение и новое
        this.max = Math.max(this.max, a);
        this.min = Math.min(this.min, a);
    }
    // Метод с двумя аргументами
    public void setValues(int a, int b) {
        // Находим максимум и минимум из текущих значений и двух новых
        this.max = Math.max(this.max, Math.max(a, b));
        this.min = Math.min(this.min, Math.min(a, b));
    }

    // Метод для вывода
    public void printInfo() {
        System.out.println("Max: " + max + ", Min: " + min);
    }
}
