import java.util.Scanner;

 class OccurencesArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size of the Array");
        int size = input.nextInt();
        int myArr[] = new int[size];
        int index=0;
        while (index<size) {
            System.out.println("Enter the element number " + (index + 1) + " : ");
            myArr[index] = input.nextInt();
            index++;
        }
        System.out.println("Eenter the number for which you want to check the occurence");
        int num = input.nextInt();
        int occurence = occuranceCheck(myArr,num);
        System.out.println("Total occurence of the given number is "+ occurence);

    }
    public static int occuranceCheck(int[] myArr, int num) {
        int occ=0;
        int index=0;
        while (index< myArr.length) {
            if (num==myArr[index]) {
                occ++;
            }
            index++;
        }
        return occ;
    }

}
