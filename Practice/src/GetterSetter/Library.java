package GetterSetter;

public class Library {
    private int noOfBook;
    private int noOfChair;
    private int employee;

    public Library(int noOfBook, int noOfChair, int employee) {
        this.noOfBook = noOfBook;
        this.noOfChair = noOfChair;
        this.employee = employee;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Library{");
        sb.append("noOfBook=").append(noOfBook);
        sb.append(", noOfChair=").append(noOfChair);
        sb.append(", employee=").append(employee);
        sb.append('}');
        return sb.toString();
    }

    public int getNoOfBook() {
        return noOfBook;
    }

    public void setNoOfBook(int noOfBook) {
        this.noOfBook = noOfBook;
    }

    public int getNoOfChair() {
        return noOfChair;
    }

    public void setNoOfChair(int noOfChair) {
        this.noOfChair = noOfChair;
    }

    public int getEmployee() {
        return employee;
    }

    public void setEmployee(int employee) {
        this.employee = employee;
    }
}
