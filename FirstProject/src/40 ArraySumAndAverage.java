import java.util.Scanner;

class ArraySumAndAverage {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.print("Enter the size of the element: ");
         int size = input.nextInt();
         int[] myArr = new int[size];
         int index = 0;
         while (index<size) {
             System.out.print("Enter element number "+(index+1)+" : ");
             myArr[index]=input.nextInt();
             index++;
         }
         long summation = isSum(myArr);
         System.out.println("Sum of the element is: "+summation);
         double average = isAvg(myArr);
         System.out.println("Average of element is: "+average);
     }
     public static long isSum(int[] myArr) {
         long sum = 0;
         int index = 0;
         while (index< myArr.length) {
             sum = sum+myArr[index];
             index++;
         }
         return sum;
     }
     public static double isAvg(int[] myArr) {
         long sum = isSum(myArr);
         double avg = (double) sum / myArr.length;
         return avg;
     }


}
