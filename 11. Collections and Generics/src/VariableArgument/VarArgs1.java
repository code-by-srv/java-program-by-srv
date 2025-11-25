package VariableArgument;

public class VarArgs1 {
    public static void main(String[] args) {
        int summation = sum(1,2,3,4,5);
        System.out.println(summation);

    }
    static int sum(int... a){   // here 'a' is like an array.
        int sum = 0;
        for (int i : a) {
            sum +=i;
        }
        return sum;
        }
    }

/*
 Method ke argument mein required data type likh ke tin dot do aur name of variable
 */