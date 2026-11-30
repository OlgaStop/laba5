package Timus;
import java.util.Scanner;

public class Timus1877 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String a = in.nextLine();
        String b = in.nextLine();

        // Преобразуем весь код в число
        int codeA = Integer.parseInt(a);
        int codeB = Integer.parseInt(b);

        // Если код первого замка чётный — вор откроет его на первом замке
        if (codeA % 2 == 0) {
            System.out.println("yes");
        }
        // Если код второго замка нечётный — вор откроет его на втором замке
        else if (codeB % 2 != 0) {
            System.out.println("yes");
        }
        else {
            System.out.println("no");
        }

        in.close();
    }
}
