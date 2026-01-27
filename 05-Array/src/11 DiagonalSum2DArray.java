class DiagonalSum2DArray {
    public static void main(String[] args) {
        int[][] myArr = ArrayUtility.input2DArray();

        int summation = sumOfDiagonal(myArr);
        System.out.println("Sum of diagonal element is: "+summation);
    }
    public static int sumOfDiagonal(int[][] arr){
        int leftSum = leftDiagonal(arr);
        int rightSum = rightDiagonal(arr);
        int sum = leftSum+rightSum;

        if (arr.length % 2 != 0){
            int index = arr.length/2;
            sum = sum - arr[index][index];

        }

        return sum;
    }
    public static int leftDiagonal(int[][] arr){
        int sum = 0;
        int i=0;
        while (i< arr.length){
            sum = sum + arr[i][i];
            i++;
        }
        return sum;
    }
    public static int rightDiagonal(int[][] arr){
        int sum = 0;
        int i = 0;
        while (i< arr.length){
            int column = arr.length-1-i;
            sum = sum + arr[i][column];
            i++;
        }
        return sum;

    }
}
