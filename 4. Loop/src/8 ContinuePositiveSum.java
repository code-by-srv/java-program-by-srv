import java.util.Scanner;

class ContinuePositiveSum {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the element ");
         int size = input.nextInt();
         int[] myArr = new int[size];
         for (int i=0;i<size;i++){
             System.out.println("Enter the element number "+(i+1));
             myArr[i] = input.nextInt();
         }

         int summation = positiveSum(myArr);
         System.out.println("Positive sum is "+summation);

     }
     public static int positiveSum(int[] arr){
         int sum=0;
        for (int positive :arr){
            if (positive<0){
                continue;
            }
            else {
                sum = sum + positive;
            }
        }
        return sum;
     }
}
