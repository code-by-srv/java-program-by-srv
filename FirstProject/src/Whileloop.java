 class Whileloop {
    public static void main(String[] args) {

        int row = 1;

        while(row<=5) {
            System.out.print("*");

            int i = 1;
            while (i<row) {
                System.out.print(" *");
                i++;

            }
            row++;
            System.out.println();


        }

    }
}
