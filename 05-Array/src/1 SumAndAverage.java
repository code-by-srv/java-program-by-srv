import java.util.Scanner;
class SumAndAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the element : ");
        int size = input.nextInt();
        int index = 0;
        int[] myArr = new int[size];
        while (index< myArr.length) {
            System.out.print("Enter the element number "+(index+1)+" : ");
            myArr[index] = input.nextInt();
            index++;
        }
        int summation = calculateSum(myArr);
        System.out.println("Sum of element is : "+summation);
        double average = calculateAvg(myArr);
        System.out.println("Average of the element is : "+average);
    }
    public static int calculateSum(int[] arr) {
        int sum = 0;
        int i = 0;
        while (i < arr.length) {
            sum = sum + arr[i];
            i++;
        }
        return sum;
    }
    public static double calculateAvg(int[] arr) {
        int sum = calculateSum(arr);
        return (double) sum/ arr.length;

    }
}
