import java.sql.SQLOutput;

class Book {
    //Instance variable
    static int totalNoOfBooks;
    String title;
    String author;
    String isbn;
    boolean isBorrowed;

    static{
    totalNoOfBooks=0;
    }
    {
        totalNoOfBooks++;
    }
    Book(String isbn,String title,String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;

    }

    void borrowBook() {
        if (isBorrowed){
            System.out.println("Book has been already borrowed");
        }
        else{
            this.isBorrowed = true;
            System.out.println("Enjoy the book");
        }
    }
    void returnBook() {
        if (isBorrowed) {
            this.isBorrowed = false;
            System.out.println("Hope you have enjoyed the book");
        }
        else {
            System.out.println("This book is already in librery");
        }
    }

     public static void main(String[] args) {
         Book bookName = new Book(isbn: "11",title: "Bhedia", author: "Vinod" );
         System.out.println(Book.totalNoOfBooks);
     }

}
