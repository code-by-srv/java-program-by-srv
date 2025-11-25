package program86;

public class Car extends Vehicle{
    void service(){
        System.out.println("No its not time for Servicing");

        super.service();
    }
}
