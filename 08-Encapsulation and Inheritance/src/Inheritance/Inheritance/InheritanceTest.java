package Inheritance.Inheritance;

public class InheritanceTest{
public static void main(String[] args) {

    Vehicle veh = new Vehicle();
    veh.commute();

    TwoWheeler tw = new TwoWheeler();
    tw.commute();
    tw.balance();

    Motorcycle mc = new Motorcycle();
    mc.commute();
    mc.balance();
    mc.start();







}

}
