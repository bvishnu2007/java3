
import java.util.Scanner;

public class SUM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxsum = arr[0];
        int currentMax = arr[0];

        int start = 0;
        int end = 0;
        int temp = 0;

        for (int j = 1; j < n; j++) {

            if (arr[j] > currentMax + arr[j]) {

                currentMax = arr[j];
                temp = j;

            } else {

                currentMax = currentMax + arr[j];

            }

            if (currentMax > maxsum) {

                maxsum = currentMax;
                start = temp;
                end = j;

            }
        }

        System.out.println("Maximum Sum: " + maxsum);

        System.out.print("Maximum Subarray: ");

        for (int j = start; j <= end; j++) {
            System.out.print(arr[j] + " ");
        }

        sc.close();
    }
}
