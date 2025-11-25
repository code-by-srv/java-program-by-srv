import java.util.Scanner;

class ForEachOccArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the array");
         int size = input.nextInt();
         int[] myArray = new int[size];
         for (int i =0; i<size; i++){
             System.out.println("Enter the element number"+(i+1));
             myArray[i]= input.nextInt();
         }
         System.out.println("Enter the number for which you want to check occurence");
         int num = input.nextInt();
         int occur = occurence(myArray,num);
         System.out.println("Total occurence is "+occur);


     }
     public static int occurence(int[] arr,int num1){
         int occ=0;
         for (int value :arr){
             if (value == num1){
                 occ++;
             }
         }
         return occ;
     }
}
