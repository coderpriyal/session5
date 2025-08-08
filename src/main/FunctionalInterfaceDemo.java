package main;

//import com.masai.entity.Math;

import com.entity.MathOperation;
import com.entity.NamePrinter;
import com.entity.integers;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.random.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class FunctionalInterfaceDemo {
    static class Employee {
        private String name;
        private String role;
        private int salary;

        public Employee(String name, String role, int salary) {
            this.name = name;
            this.role = role;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public String getRole() {
            return role;
        }

        public int getSalary() {
            return salary;
        }

        private static Arrays employees;
        private static Object Employee;

        @Override
        public String toString() {
            return name + " - " + role + " - " + salary;
        }
    }

        public static void main(String[] args) {
            MathOperation multiplication = new MathOperation() {
                @Override
                public int operate(int a, int b) {
                    return a * b;
                }
            };

            MathOperation mul = (a, b) -> a * b;
            System.out.println("Multiplication: " + mul.operate(10, 20));
            NamePrinter printer = (String name) -> System.out.println(name);
            printer.printName("Priyal");

            MathOperation add = integers::som;

            int result = add.operate(10, 20);
            System.out.println("Sum: " + result);

            Consumer<String> printerr = (s) -> System.out.println(s);
            printerr.accept("Hello hey");

            Predicate<Integer> isEven = (n) -> n % 2 == 0;
            Predicate<Integer> isOdd = (n) -> n % 2 != 0;

            System.out.println(isEven.test(4));
            System.out.println(isOdd.test(7));

            Function<Integer, String> concatInt = (n) -> "Number - " + n;
            System.out.println(concatInt.apply(134));

            Supplier<Double> getRandomGeneratedValue = () -> Math.random();
            System.out.println(getRandomGeneratedValue.get());

            List<String> names = List.of("Priyal", "Tejal", "Alfiya", "Alekya", "Azhar", "Praneel");

            names.stream().filter(n -> n.startsWith("T")).map(String::toUpperCase).sorted().forEach(n -> System.out.println(n));

            List<String> newNames = names.stream().filter(n -> n.startsWith("A")).map(String::toUpperCase).sorted().collect(Collectors.toList());
            long numNames = names.stream().filter(n -> n.startsWith("A")).map(String::toUpperCase).sorted().count();
            System.out.println("Total names " + numNames);
            System.out.println(newNames);

            getEvenNumbers();
            getEmployees();
            Alphabets();
            getlist();
        }



    static void getEvenNumbers() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenNumbers = numbers.stream().
                filter(n -> n % 2 == 0).
                collect(Collectors.toList());
        System.out.println(evenNumbers);
    }

    static List<Employee> employees = Arrays.asList(
            new Employee("Alice", "Developer", 80000),
            new Employee("Bob", "Tester", 60000),
            new Employee("Charlie", "Developer", 90000)
    );

    static void getEmployees() {
        List<String> developers = employees.stream().filter(e -> e.getRole().equals("Developer")).map(Employee::getName).collect(Collectors.toList());
        System.out.println("Developers: " + developers);

        List<Employee> sorted  = employees.stream().sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());
        System.out.println("Sorted by Salary: " + sorted);
    }

    static void Alphabets()
    {
        List<String> words = Arrays.asList("Apple", "Ball", "Ant", "Bat");
        long count = words.stream().filter(w -> w.startsWith("A")).count();
        System.out.println(count);
    }
    static void getlist()
    {
        List<Integer> list = Arrays.asList(1,2,3,3,3,4);
        List<Integer>unique = list.stream().distinct().collect(Collectors.toList());
        System.out.println(unique);
    }


}
