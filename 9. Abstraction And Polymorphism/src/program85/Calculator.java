package program85;

public class Calculator {
    int add(int a, int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }

    public static void main(String[] args) {
        Calculator cal = new Calculator();
        System.out.println(cal.add(4,5));
        System.out.println(cal.add(3,4,7));
        System.out.println(cal.add(21.45,34.54));
    }
}
