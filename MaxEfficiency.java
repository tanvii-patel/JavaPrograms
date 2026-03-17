import java.util.Arrays;

public class MaxEfficiency {
    
    public static int maxProduct(int[] arr) {
        int n = arr.length;

        Arrays.sort(arr);

        int product1 = arr[n-1] * arr[n-2] * arr[n-3];
        int product2 = arr[0] * arr[1] * arr[n-1];

        return Math.max(product1, product2);
    }

    public static void main(String[] args) {

        int[] arr = {1, 10, -5, 1, -100};

        System.out.println("Maximum efficiency = " + maxProduct(arr));
    }
}