import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the element: ");
        int size = input.nextInt();
        int[] myArr = new int[size];
        int index = 0;
        while (index< myArr.length) {
            System.out.println("Enter the element number "+(index+1)+" : ");
            myArr[index] = input.nextInt();
            index++;
        }
        return myArr;
    }
    public static void displayArray(int[] myArr) {
        int i = 0;
        while (i< myArr.length) {
            System.out.println(myArr[i] + " ");
            i++;
        }
        System.out.println();
    }
}
