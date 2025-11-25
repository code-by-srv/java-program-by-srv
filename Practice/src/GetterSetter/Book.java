package GetterSetter;

public class Book {
    public static void main(String[] args) {
        Library lib = new Library(5000,200,20);
        System.out.println(lib);
        System.out.printf("No books is: %d, No of chairs are: %d," +
                "No of Employees are: %d\n",lib.getNoOfBook(),lib.getNoOfChair(),lib.getEmployee());

        lib.setNoOfBook(10000);
        lib.setNoOfChair(300);
        lib.setEmployee(35);
        System.out.println(lib);

        System.out.println(lib.getNoOfBook());
    }
}
