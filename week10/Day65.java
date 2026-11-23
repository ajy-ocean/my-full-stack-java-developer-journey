import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Day65 {

    @FunctionalInterface
    interface Greeting {
        void greet(String name);
    }

    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }

    @FunctionalInterface
    interface NumberChecker {
        boolean check(int number);
    }

    public static void main(String[] args) {

        Greeting greeting = name -> System.out.println("Welcome to the company, " + name + "!");

        Calculator calculator = (a, b) -> a + b;
        NumberChecker numberChecker = number -> number % 2 == 0;

        greeting.greet("Rahul");
        System.out.println("Addition: " + calculator.calculate(20, 30));

        System.out.println("Is 24 even? " + numberChecker.check(24));

        Consumer<String> employeeGreeting = name -> System.out.println("Hello, employee " + name);
        employeeGreeting.accept("Priya");

        Supplier<Double> employeeSalary = () -> 45000.00;
        System.out.println("Employee Salary: " + employeeSalary.get());

        Predicate<Integer> adultCheck = age -> age >= 18;

        System.out.println("Is age 25 an adult? " + adultCheck.test(25));

        System.out.println("Is age 16 an adult? " + adultCheck.test(16));

        Function<String, Integer> nameLength = name -> name.length();

        System.out.println("Length of Rahul: " +  nameLength.apply("Rahul"));
        System.out.println("Length of Rahul: " +  nameLength.apply("Priya"));

        List<String> employees  = new ArrayList<>(
                Arrays.asList(
                        "Rahul",
                        "Priya",
                        "Amit",
                        "Sneha",
                        "Kara"
                )
        );

        System.out.println("All Employees");

        employees.forEach(name -> System.out.println(name));

        employees.sort((name1, name2) -> name1.compareTo(name2));

        employees.forEach(name -> System.out.println(name));

        employees.sort((name1, name2) -> name2.compareTo(name1));

        employees.forEach(name -> System.out.println(name));

        employees.forEach(name -> {
            if (name.toLowerCase().contains("a")) {
                System.out.println(name);
            }
        });

        Runnable task1 = () -> System.out.println("Employee report is being generated");
        Runnable task2 = () -> System.out.println("Employee salary report is being generated");

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();
    }
}

/*

# Day 65 – Part F: Conceptual Questions and Answers

### Q1. What is the difference between a lambda expression and an anonymous class?

Answer:

A lambda expression is a short and concise way to implement a functional interface, whereas an anonymous class is an unnamed class used to provide an implementation of an interface or extend a class without creating a separate class file in the source code.

Example of Lambda Expression:

java

```java
Runnable task = () -> System.out.println("Hello");
```

Example of Anonymous Class:

java

```java
Runnable task = new Runnable() {
    @Override
    public void run() {
        System.out.println("Hello");
    }
};
```

Differences:

1. Lambda expressions have shorter and simpler syntax.
2. Anonymous classes require more code.
3. Lambda expressions can implement functional interfaces.
4. Anonymous classes can implement interfaces with multiple abstract methods or extend classes.
5. In a lambda expression, `this` refers to the enclosing object, whereas in an anonymous class, `this` refers to the anonymous class instance.

### Q2. Why must a lambda expression have a target functional interface?

Answer:

A lambda expression must have a target functional interface because the functional interface tells Java which method the lambda expression needs to implement.

It helps Java understand:

1. The number of parameters.
2. The data types of parameters.
3. The return type.
4. The method that the lambda expression implements.

Example:

java

```java
Function<Integer, Integer> square = n -> n * n;

System.out.println(square.apply(5));
```

Output:

text

```text
25
```

Here, `Function<Integer, Integer>` is the target functional interface. It accepts an Integer and returns an Integer.

### Q3. What is the difference between Consumer and Supplier?

Answer:

Consumer and Supplier are built-in functional interfaces available in the `java.util.function` package.

Consumer:

- Accepts one input.
- Does not return any result.
- Uses the `accept()` method.
- Mainly used to perform operations on data.

Supplier:

- Does not accept any input.
- Returns a result.
- Uses the `get()` method.
- Mainly used to supply or provide data.

Example:

java

```java
Consumer<String> printName =
    name -> System.out.println(name);

Supplier<Integer> getAge =
    () -> 25;

printName.accept("Rahul");

System.out.println(getAge.get());
```

Output:

text

```text
Rahul
25
```

### Q4. What is the difference between Predicate and Function?

Answer:

Predicate and Function are built-in functional interfaces available in the `java.util.function` package.

Predicate:

- Accepts one input.
- Returns a boolean value (`true` or `false`).
- Uses the `test()` method.
- Mainly used for checking conditions.

Function:

- Accepts one input.
- Returns a result.
- Uses the `apply()` method.
- Mainly used for transforming one value into another.

Example:

java

```java
Predicate<Integer> checkAge =
    age -> age >= 18;

Function<String, Integer> getLength =
    name -> name.length();

System.out.println(checkAge.test(20));

System.out.println(getLength.apply("Rahul"));
```

Output:

text

```text
true
5
```

### Q5. Why must captured local variables be final or effectively final?

Answer:

A lambda expression can access local variables from its enclosing method only if those variables are final or effectively final.

Effectively final means that a variable is initialized once and its value is not changed or reassigned afterward.

This restriction helps Java maintain predictable behavior when lambda expressions access local variables, especially when used in multithreading.

Valid Example:

java

```java
int salary = 45000;

Runnable task = () ->
    System.out.println(salary);

task.run();
```

Output:

text

```text
45000
```

Invalid Example:

java

```java
int salary = 45000;

salary = 50000;

Runnable task = () ->
    System.out.println(salary);
```

This produces a compilation error because the local variable `salary` was reassigned before being captured by the lambda expression.

 */