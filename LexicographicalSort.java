import java.util.Scanner;
import java.util.Arrays;

public class LexicographicalSort {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] arr = new String[n];

        System.out.println("Enter the strings:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }

        Arrays.sort(arr);   // Sorts in lexicographical order

        System.out.println("Strings in lexicographical order:");
        for(String str : arr) {
            System.out.println(str);
        }
    }
}
