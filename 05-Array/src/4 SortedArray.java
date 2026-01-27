import java.util.Scanner;

class SortedArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = input.nextInt();
        int[] myArr = new int[size];
        int index = 0;
        while (index< myArr.length) {
            System.out.println("Enter the element number "+(index+1));
            myArr[index] = input.nextInt();
            index++;
        }
        boolean decr = isDecreasing(myArr);
        boolean incr = isIncreasing(myArr);
        if (decr  || incr) {
            System.out.println("Your array is sorted");
        }
        else{
            System.out.println("Your array is not sorted");
        }
    }
    public static boolean isDecreasing(int[] arr) {
        int i = 0;
        while (i< arr.length-1) {
            if (arr[i+1]<arr[i]) {
                return true;
            }
            i++;
        }
        return false;
    }
    public static boolean isIncreasing(int[] arr) {
        int i = 0;
        while (i< arr.length-1){
            if (arr[i+1]>arr[i]){
                return true;
            }
            i++;
        }
        return false;
    }

}