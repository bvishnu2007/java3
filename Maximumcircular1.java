
import java.util.Scanner;
public class Maximumcircular1 {
    




    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            return;
        }

        int[] arr = new int[n];

        int totalSum = 0;

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum = totalSum + arr[i];
        }

        int currentMax = arr[0];
        int maxSum = arr[0];

        int currentMin = arr[0];
        int minSum = arr[0];

        for (int i = 1; i < n; i++) {

            // Maximum Kadane
            currentMax = Math.max(arr[i], currentMax + arr[i]);

            maxSum = Math.max(maxSum, currentMax);

            // Minimum Kadane
            currentMin = Math.min(arr[i], currentMin + arr[i]);

            minSum = Math.min(minSum, currentMin);
        }

        if (maxSum < 0) {

            System.out.println("Maximum Circular Sum: " + maxSum);

        } else {

            int circularSum = totalSum - minSum;

            int answer = Math.max(maxSum, circularSum);

            System.out.println("Normal Maximum Sum: " + maxSum);
            System.out.println("Minimum Subarray Sum: " + minSum);
            System.out.println("Total Sum: " + totalSum);
            System.out.println("Circular Sum: " + circularSum);

            System.out.println("Maximum Circular Sum: " + answer);
        }

        sc.close();
    }
}
