package VariableArgument;

public class VarArgs3 {
    public static void main(String[] args) {
        printMany("i","am","saurav");

    }
    static void printMany(String...str){   // here 'str' is like an array.
        for (String i : str) {
            System.out.print(i);
        }
    }
}
