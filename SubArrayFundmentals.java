
import java.util.*;

public class SubArrayFundmentals {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;

        for (int j = 0; j < n; j++) {

            for (int k = j; k < n; k++) {

                for (int l = j; l <= k; l++) {
                    System.out.print(arr[l] + " ");
                }

                System.out.println(
                    "| Start: " + j + " End: " + k
                );

                count++;
            }
        }

        System.out.println("Total subarrays: " + count);

        sc.close();
    }
}
