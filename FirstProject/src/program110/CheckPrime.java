package program110;

public class CheckPrime {
    public static void main(String[] args) {
        Prime number = num -> {
            for (int i = 2; i < num; i++) {
                if (num % i == 0){
                    return false;
                }
            }
            return true;
        };
        System.out.println(number.isPrime(5));
    }
}
