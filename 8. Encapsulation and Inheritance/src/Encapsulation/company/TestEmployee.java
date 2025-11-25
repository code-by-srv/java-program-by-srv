package Encapsulation.company;

public class TestEmployee {
    public static void main(String[] args) {
        Employee emp = new Employee("saurav",30,50000);
        System.out.println(emp.getEmployeeDetail());
        emp.setName("muntun");
        emp.setAge(50);
        emp.setSalary(60000);
        System.out.println(emp.getEmployeeDetail());
    }
}
