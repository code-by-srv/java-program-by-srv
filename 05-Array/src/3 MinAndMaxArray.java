import java.util.Scanner;

class MinAndMaxArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the element");
         int size = input.nextInt();
         int[] myArr = new int[size];
         int index = 0;
         while (index<size) {
             System.out.println("Enter element number "+(index+1)+(" : "));
             myArr[index] = input.nextInt();
             index++;
         }
         int min = getMin(myArr);
         int max = getMax(myArr);

         System.out.println("Min number of array is : "+min);
         System.out.println("Max number of the array is :"+max);

     }
     public static int getMin(int[] arr) {
         int minNum = arr[0];
         int i = 1;
         while (i< arr.length){
             if (arr[i]<minNum){
                 minNum = arr[i];  // Update minNum till loop is completed
             }
             i++;
         }
         return minNum;
     }
     public static int getMax(int[] arr) {
         int maxNum = arr[0];
         int i = 1;
         while (i< arr.length){
             if (arr[i]>maxNum){
                 maxNum = arr[i];  // Update maxNum till loop is completed
             }
             i++;
         }
         return maxNum;
     }
}
