package Program82;

public class TestArray {
    public static void main(String[] args) {
        ArrayOperation aop = new ArrayOperation(new int[]{4,5,7,9});
        ArrayOperation.statistics aos = aop.new statistics();
        System.out.println(aos.mean());
    }

}
