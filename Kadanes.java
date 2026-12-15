import java.util.Scanner;

public class Kadanes {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int maxsum=arr[0];
        int currentMax=arr[0];
        int minSum=arr[0];
        int currentMin=arr[0];
        int start=0;
        int end=0;
        int temp=0;
        for(int i=1;i<n;i++)
        {
            currentMax=Math.max(arr[i], currentMax+arr[i]);
            maxsum=Math.max(maxsum,currentMax);
            currentMin=Math.min(arr[i],currentMin+arr[i]);
            minSum=Math.min(minSum,currentMin);
         
          
        }
        System.out.println("maximum sum :"+maxsum);
        System.out.println("minimum sum :"+minSum);


}
}
