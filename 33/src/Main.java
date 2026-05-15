import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Введите x: ");
        double x = scan.nextDouble();
        System.out.print("Введите y: ");
        double y = scan.nextDouble();

        Number number = new Number(x, y);
        try {
            number.one();
        } catch (MessageException e) {
            System.out.println(e.getMessage());
        }
    }
}