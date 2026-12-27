package io.tince.mastering.java.steam;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeDemo {
    static void main() {
        List<Employee> employees = List.of(new Employee("Ali", "IT", 5000, 30), new Employee("Ayse", "IT", 7000, 35), new Employee("Mehmet", "HR", 4000, 28), new Employee("Zeynep", "HR", 4500, 41), new Employee("Can", "Finance", 6000, 33), new Employee("Elif", "IT", 8000, 45));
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
        // ----
        // 1) Group employees by department, but keep only their names.
        //    groupingBy(classifier, downstream): downstream decides what to do with each group.
        //    mapping(Employee::name, toList()): convert each employee to a name, collect into a List.
        Map<String, List<String>> namesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println(namesByDepartment);

        // 2) Count employees per department.
        //    counting() returns a Long for each group.
        Map<String, Long> countsByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.counting()));
        System.out.println(countsByDepartment);

        // 3) Average salary per department.
        //    averagingDouble(...) computes the average of a double value for each group.
        Map<String, Double> salaryAvgByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)));
        System.out.println(salaryAvgByDepartment);

        // 4) Split employees into two groups: salary >= 6000 (true) and below (false).
        //    partitioningBy always gives exactly two keys: true and false.
        Map<Boolean, List<String>> namesBySalaryIsAtLeast6000 = employees.stream()
                .collect(Collectors.partitioningBy(
                        employee -> employee.salary() >= 6000,
                        Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println(namesBySalaryIsAtLeast6000);

        // 7) Find the highest-paid employee in each department.
        //     Result type: Map<String, Optional<Employee>>.
        Map<String, Optional<Employee>> employeesByHigherIncome = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::salary))));
        System.out.println(employeesByHigherIncome);

        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3), List.of(4, 5));
        List<Integer> list = nested.stream().flatMap(List::stream).toList();
        System.out.println(list);

        Stream.of("a", "b", "c")
                .filter(x -> { System.out.println("filter " + x); return true; })
                .map(x -> { System.out.println("map " + x); return x.toUpperCase(); })
                .toList();

        Stream.of("a", "b", "c")
                .filter(x -> { System.out.println("filter " + x); return true; })
                .findFirst();
    }
}
