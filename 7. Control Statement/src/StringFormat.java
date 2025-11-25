// To avoid concatenation(chaining of strings) we use printf specifier.

 class StringFormat {
     public static void main(String[] args) {
         String name = "saurav";
         int marks = 85;

         System.out.printf("hello %s, your marks is %d",name,marks);
     }
}
