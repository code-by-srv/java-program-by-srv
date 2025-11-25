package package1.subpackage1;

public class House {
    public static void main(String[] args) {
        Colony cln = new Colony(20,150,3);

        System.out.printf("Toal house: %d, No of residents: %d, No of gates: %d",cln.getNoOfHouses(),cln.getNoOfResidents(),cln.getNoOfGates());
        System.out.println();
        cln.setNoOfHouses(40);
        cln.setNoOfResidents(300);
        cln.setNoOfGates(4);
        System.out.printf("Total houses: %d, No of residents: %d, No of Gates: %d",cln.getNoOfHouses(),cln.getNoOfResidents(),cln.getNoOfGates());

        System.out.println(cln.getNoOfHouses());

    }
}
