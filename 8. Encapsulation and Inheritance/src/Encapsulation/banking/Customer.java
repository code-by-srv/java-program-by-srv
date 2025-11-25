package Encapsulation.banking;

public class Customer {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("8888","sanuj");
        account.depositMoney(100);
        System.out.println(account.withdrawMoney(600));
        account.depositMoney(-40);
        System.out.println(account.withdrawMoney(0));


    }
}
