package PassBy.value;

public class Value {
    public static void main(String[] args) {
        int x = 8;
        int y = 5;

        int sum = add(x,y);
        System.out.printf("x=%d, y=%d, sum=%d",x,y,sum);
    }
    public static int add(int a, int b){
        return a=99;
    }
}
/*
 You can return any value to sum but original value of x & y will never
 change because only copy of the primitive variable value passes in
 method argument.
 */