package package1.subpackage1;

public class Colony {
    private int noOfHouses;
    private int noOfResidents;
    private int noOfGates;

    public Colony(int noOfHouses, int noOfResidents, int noOfGates) {
        this.noOfHouses = noOfHouses;
        this.noOfResidents = noOfResidents;
        this.noOfGates = noOfGates;
    }

    public int getNoOfHouses() {
        return noOfHouses;
    }

    public void setNoOfHouses(int noOfHouses) {
        this.noOfHouses = noOfHouses;
    }

    public int getNoOfResidents() {
        return noOfResidents;
    }

    public void setNoOfResidents(int noOfResidents) {
        this.noOfResidents = noOfResidents;
    }

    public int getNoOfGates() {
        return noOfGates;
    }

    public void setNoOfGates(int noOfGates) {
        this.noOfGates = noOfGates;
    }
}
