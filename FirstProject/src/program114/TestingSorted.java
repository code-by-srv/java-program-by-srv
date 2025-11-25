package program114;

import java.util.List;

class TestingSorted {
     public static void main(String[] args) {
         List<Employee> employees = List.of(
                 new Employee("Ram",5000),
                 new Employee("Tom",2000),
                 new Employee("Juli",3000),
                 new Employee("Ross",4000)
         );

         employees.stream()
                 .sorted((emp1, emp2) -> Integer.compare(emp1.getSalary(), emp2.getSalary()))
                 .forEach(System.out::println);

     }
}
