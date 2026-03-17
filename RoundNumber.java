import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class RoundNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double num = sc.nextDouble();

        System.out.print("Enter number of decimal places: ");
        int n = sc.nextInt();

        BigDecimal bd = new BigDecimal(num);
        bd = bd.setScale(n, RoundingMode.HALF_UP);

        System.out.println("Rounded number: " + bd);
    }
}