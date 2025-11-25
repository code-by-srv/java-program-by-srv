package VariableArgument;

public class VarArgs2 {
    public static void main(String[] args) {
        int summation = sum(5,8,7,2,3,4,5);
        System.out.println(summation);
    }
    static int sum(int first,int second,int...a){
        int sum = first + second;
        for (int i : a) {
            sum += i;
        }
        return sum;
    }
}
/*
 If we want to pass fixed two arguments 'first' and 'second' and later variable
 argument as per our requirement then it is kind of rule that write fixed argument
 first then write variable argument in method syntax.
 */