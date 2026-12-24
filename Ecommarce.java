import java.util.*;

public class Ecommerce {
    


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of orders:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter order IDs:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < n; i++) {

            if (seen.contains(arr[i])) {
                duplicates.add(arr[i]);
            } else {
                seen.add(arr[i]);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate order IDs found");
        } else {
            System.out.println("Duplicate order IDs:");

            for (int id : duplicates) {
                System.out.println(id);
            }
        }

        sc.close();
    }
}


