import java.util.Scanner;

 class numberOfOccurences {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of element");
        int size = input.nextInt();
        int[] myArr = new int[size];
        int index = 0;
        while (index< myArr.length) {
            System.out.println("Enter the element number "+(index+1)+" : ");
            myArr[index] = input.nextInt();
            index++;
        }
        System.out.println("Enter the number for which you want to check occurence");
        int num = input.nextInt();
        int occurence = checkOccurence(myArr,num);
        System.out.println("Total occurence of "+(num)+ " in the array is : "+occurence);
    }
    public static int checkOccurence(int[] arr, int num) {
        int occ = 0;
        int i = 0;
        while (i< arr.length) {
            if (arr[i] == num) {
                occ++;
            }
            i++;
        }
        return occ;
    }
}
