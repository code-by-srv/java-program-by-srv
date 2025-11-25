/* If there is a conflict of name and we want to use instance variable
then we can use "this" keyword to resolve the name conflict.*/

 class NameConflictInstanceVariable {

         //Instance variable
         static int totalNoOfBooks;
         String title;
         String author;
         String isbn;
         boolean isBorrowed;


         NameConflictInstanceVariable(String isbn, String title, String author) {
             this.isbn = isbn;   // "this" keyword is used for name conflict resolution
             this.title = title;
             this.author = author;
         }

     NameConflictInstanceVariable(String isbn) {
             this(isbn, "Unknown", "Unknown");

         }

         void borrowBook() {
             if (isBorrowed) {
                 System.out.println("Book has been already borrowed");
             } else {
                 this.isBorrowed = true;
                 System.out.println("Enjoy the book");
             }
         }

         void returnBook() {
             if (isBorrowed) {
                 this.isBorrowed = false;
                 System.out.println("Hope you have enjoyed the book");
             } else {
                 System.out.println("This book is already in librery");
             }
         }

 }