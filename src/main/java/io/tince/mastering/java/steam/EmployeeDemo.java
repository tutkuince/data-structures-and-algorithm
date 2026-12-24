package io.tince.mastering.java.steam;

import java.util.Comparator;
import java.util.List;

public class EmployeeDemo {
    static void main() {
        List<Employee> employees = List.of(
                new Employee("Ali", "IT", 5000, 30),
                new Employee("Ayse", "IT", 7000, 35),
                new Employee("Mehmet", "HR", 4000, 28),
                new Employee("Zeynep", "HR", 4500, 41),
                new Employee("Can", "Finance", 6000, 33),
                new Employee("Elif", "IT", 8000, 45)
        );
        List<String> names = employees.stream().map(Employee::name).toList();
        List<String> rich = employees.stream().filter(employee -> employee.salary() > 5000).map(Employee::name).toList();
        List<String> sortedNames = employees.stream().map(Employee::name).sorted().toList();
        List<String> top3 = employees.stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).limit(3).map(Employee::name).toList();
        long itEmployeeCount = employees.stream().filter(employee -> "IT".equals(employee.department())).count();
        double totalSalary = employees.stream().mapToDouble(Employee::salary).sum();
        String highestPaidEmployee = employees.stream().max(Comparator.comparingDouble(Employee::salary)).map(Employee::name).orElse("none");
        boolean olderThanFortyFour = employees.stream().anyMatch(employee -> employee.age() > 44);
        System.out.println(names);
        System.out.println(rich);
        System.out.println(sortedNames);
        System.out.println(top3);
        System.out.println(itEmployeeCount);
        System.out.println(totalSalary);
        System.out.println(highestPaidEmployee);
        System.out.println(olderThanFortyFour);

    }
}
