public class Maximum {

    public static void main(String[] args) {

        int[] arr = {-2,1,-3,4,-1, 2,1,-5,4 };
                int maximum=0;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {
                    int sum=0;

                for (int k = i; k <= j; k++) {

                    System.out.print(arr[k] + " ");
                    sum=sum+arr[k];
                }

                if(maximum<=sum)
                {
                maximum=sum;
                
                }
                    System.out.println("sum:" +sum);

                


            }



        }
                    System.out.println("maximum value:" +maximum);

    }
}
