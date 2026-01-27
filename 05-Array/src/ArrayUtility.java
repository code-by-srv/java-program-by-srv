import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of the element");
        int size = input.nextInt();
        int[] myArr = new int[size];
        int index = 0;
        while (index<size){
            System.out.println("Enter the element number "+(index+1)+" : ");
            myArr[index] = input.nextInt();
            index++;
        }
        return myArr;
    }
    public static int[][] input2DArray() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of the rows");
        int rows = input.nextInt();
        System.out.println("Enter the size of the columns");
        int columns = input.nextInt();
        int[][] myArr = new int[rows][columns];
        int i=0;
        while (i<rows){
            int j = 0;
            while (j<columns){
                System.out.println("Enter element of the" +(i+1)+ "row"+
                        (j+1)+" column" );
                myArr[i][j] = input.nextByte();
                j++;
            }
            i++;
        }
        return myArr;
    }

}
