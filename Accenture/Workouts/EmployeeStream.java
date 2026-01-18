import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeStream {

    public static void main(String[] args) {
        op();
    }

    static void op() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Jobin", "RnD", 10000L));
        employees.add(new Employee("Rahul", "DO", 25000L));
        employees.add(new Employee("Sneha", "HR", 18000L));
        employees.add(new Employee("Amit", "RnD", 22000L));
        employees.add(new Employee("Priya", "Finance", 27000L));
        
        System.out.println("Hightest Salary : ");
        employees.stream().max(Comparator.comparingLong(Employee::getSalary)).ifPresent(System.out::println);

        Map<String, Optional<Employee>> maxPerDepartmentMap =  employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparingLong(Employee::getSalary))));
        System.out.println(maxPerDepartmentMap);

        Map<String, Double> averategPerDepartmentMap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingLong(Employee::getSalary)));
        System.err.println(averategPerDepartmentMap);

        Optional<Employee> secondHighest =  employees.stream()
            .collect(Collectors
                .collectingAndThen(
                    Collectors.toList(),
                    list -> list.stream()
                        .sorted(Comparator.comparingLong(Employee::getSalary).reversed())
                        .skip(1)
                        .findFirst()
                ));
        System.out.println(secondHighest);

        Map<String, Optional<Employee>> secondHighestPerDepart =  employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors
                .collectingAndThen(
                    Collectors.toList(),
                    list -> list.stream()
                        .sorted(Comparator.comparingLong(Employee::getSalary).reversed())
                        .skip(1)
                        .findFirst()
                )
            ));
        System.out.println(secondHighestPerDepart);

    }

    public static class Employee {
        String name;
        String department;
        Long salary;

        public Employee(String name, String department, Long salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public Long getSalary() {
            return salary;
        }
        @Override
        public String toString() {
            return "Employee{name='" + name + '\'' +
                    ", department='" + department + '\'' +
                    ", salary=" + salary + '}';
        }
    }
}


