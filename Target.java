public class Target {
   public static void main(String[] args) {
    int[] arr={1,2,4,6,8,9};
 int target=10;
    for(int i=0;i<arr.length-1;i++)
    {
        if(arr[i]+arr[i+1]==target)
        {
            System.out.println(arr[i]+ " "+arr[i+1]);
        }
    }
   } 
}
