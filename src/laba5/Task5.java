package laba5;
public class Task5 {
    private int value;

    // Конструктор, работающий по тому же принципу, что и метод
    public Task5(int val) {
        setValue(val);
    }

    public Task5() {
        setValue();
    }

    // Метод без аргументов (устанавливает 0)
    public void setValue() {
        this.value = 0;
    }

    // Метод с аргументом (ограничивает значение до 100)
    public void setValue(int val) {
        if (val > 100) {
            this.value = 100;
        } else {
            this.value = val;
        }
    }

    // Метод для проверки значения
    public void checkValue() {
        System.out.println("Текущее значение поля: " + this.value);
    }
}
