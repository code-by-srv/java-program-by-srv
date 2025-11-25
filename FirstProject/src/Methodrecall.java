 class Methodrecall {
    public static void main(String[] args) {

        greeting();
        int num = summation();
        System.out.println("The sum is:" + num );
    }
    public static void greeting()  {
        System.out.println("Welcome to Coding");
    }
    public static int summation() {
        int a = 4;
        int b = 8;
        int sum = a+b;
        return sum;
    }
}
