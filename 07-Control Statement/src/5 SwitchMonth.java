import java.util.Scanner;

class Month {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the month in number");
         int month = input.nextInt();
         Month name = new Month();
         String mnt = name.monthName(month);
         System.out.println("Month name is "+mnt);
     }
      String monthName(int month){
         String output = switch (month){
             case 1 -> "January";
             case 2 -> "February";
             case 3 -> "March";
             case 4 -> "April";
             case 5 -> "May";
             case 6 -> "Jene";
             case 7 -> "July";
             case 8 -> "August";
             case 9 -> "September";
             case 10 -> "October";
             case 11 -> "November";
             case 12 -> "December";
             default -> "Invalid months";

         };
         return output;
     }
}
