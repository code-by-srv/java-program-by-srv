package Program82;

public class ArrayOperation {
    private int[] myArr;

    public ArrayOperation(int[] myArr) {
        this.myArr = myArr;
    }

    public  class statistics {

        double mean(){
            double sum = 0;
            for (int number : myArr) {
                sum += number;
                
            }
            return sum/myArr.length;
        }
        double median(){
            return 0;
        }

    }

}
