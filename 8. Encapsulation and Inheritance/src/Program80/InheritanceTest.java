package Program80;

public class InheritanceTest {
    public static void main(String[] args) {

        Book bk = new Book();
        bk.checkOut();
        bk.returnItem();

        Magazine mz = new Magazine();
        mz.checkOut();
        mz.returnItem();

        Dvd dvd = new Dvd();
        dvd.checkOut();
        dvd.returnItem();
    }
}
