import java.util.Scanner;

class ForEachMaxArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the element");
         int size = input.nextInt();
         int[] myArr = new int[size];
         for (int i = 0;i<size;i++){
             System.out.println("Enter the number "+(i+1)+" element:");
             myArr[i] = input.nextInt();
         }
         int max = Integer.MIN_VALUE;
         for (int num : myArr){ // syntax of for each loop, it read all the elements of the array or string one by one.
             if (max<num){
                 max=num;
             }
         }
         System.out.println("Maximum element of array is: "+max);
     }
}
