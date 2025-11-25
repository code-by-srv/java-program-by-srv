 class Concatenation {
     public static void main(String[] args) {
         String firstName = "Saurav";
         String lastName = "kumar";
         String fullName = firstName + " " + lastName;

         String fullNamecon = firstName.concat(" ").concat(lastName);

         System.out.println(fullName);
         System.out.println(fullNamecon.toUpperCase());
     }
}

// We can use + operator to concatenation or we can use concat method for concatenation of string, both are right.