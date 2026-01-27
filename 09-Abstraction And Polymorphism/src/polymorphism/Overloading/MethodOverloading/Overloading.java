package polymorphism.Overloading.MethodOverloading;

public class Overloading {

    public int add(int a,int b){
        return a+b;
    }
    public String add(String a, String b){
        return a.concat(b);  // you can also do a+b
    }
    public int add(int a,int b,int c,int d){
        return a+b+c+d;
    }

    public static void main(String[] args) {
        Overloading over = new Overloading();
        System.out.println(over.add(5,8));
        System.out.println(over.add("Ram","Manohar"));
        System.out.println(over.add(3,4,5,6));

    }
}
