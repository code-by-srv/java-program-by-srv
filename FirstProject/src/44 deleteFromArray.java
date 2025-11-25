import java.util.Scanner;

class deleteFromArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int[] myArr = ArrayUtility.inputArray();
         System.out.println("Enter the number you want to delete");
         int num = input.nextInt();
         int[] newArr = deleteArray(myArr, num);
         System.out.println("Here is your new array");
         ArrayUtility.displayArray(newArr);

     }
     public static int[] deleteArray(int[] myArr, int num) {
         int occ = OccurencesArray.occuranceCheck(myArr, num);
         if (occ==0) {
             return myArr;
         }
         int newsize = myArr.length - occ;
         int[] newArr = new int[newsize];

         int i = 0, j=0;
         while (j<myArr.length) {
             if (myArr[j] != num){
                 newArr[j] = newArr[i];
                 j++;
             }
             i++;
         }
         return newArr;

     }
}
