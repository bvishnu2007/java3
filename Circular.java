public class Circular {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int index=0;
        for(int i=0;i<8;i++)
        {
            System.out.print(arr[index] +" ");
            index=(index+1)%arr.length;
        }
    }
    
}
