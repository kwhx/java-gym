# Core Java (Refined Notes)

These notes are short on purpose. Try to answer the recall questions before looking back.

## How Java works

- Java code is written in a `.java` file.
- The compiler changes it into bytecode in a `.class` file.
- The JVM runs the bytecode.
- JDK: tools for writing and compiling Java.
- JRE: JVM plus libraries needed to run Java.
- JVM: runs bytecode.

```text
Java code -> compiler -> bytecode -> JVM -> machine code
```

Recall: What does the compiler create? What makes Java work on different operating systems?

## Data types

Primitive types are `byte`, `short`, `int`, `long`, `float`, `double`, `char`, and `boolean`.

- Primitive variables store simple values.
- Reference variables store a reference to an object.
- Local variables must get a value before use.
- Instance fields get default values such as `0`, `false`, and `null`.

```java
int age = 20;
double price = 12.5;
char grade = 'A';
boolean passed = true;
String name = "Sam";
```

Recall: Which types are primitive? Do local variables get default values?

## Operators

- Arithmetic: `+`, `-`, `*`, `/`, `%`
- Comparison: `==`, `!=`, `>`, `<`, `>=`, `<=`
- Logical: `&&`, `||`, `!`
- Assignment: `=`, `+=`, `-=`, `*=`, `/=`
- Increment/decrement: `++`, `--`

- `==` compares primitive values.
- Use `.equals()` to compare object content, such as string content.

```java
String a = new String("java");
String b = new String("java");
System.out.println(a.equals(b)); // true
```

Recall: What is the result of `10 / 3` when both values are `int`?

## Conditional statements

```java
if (marks >= 40) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

- `if` is useful for conditions and ranges.
- `switch` is useful for fixed choices.

```java
switch (day) {
    case 1 -> System.out.println("Monday");
    case 2 -> System.out.println("Tuesday");
    default -> System.out.println("Other");
}
```

## Loops

- `for`: use when the number of runs is known.
- `while`: check the condition before each run.
- `do-while`: run once before checking the condition.
- `break`: leave the loop.
- `continue`: skip the current run.

```java
for (int i = 1; i <= 3; i++) {
    System.out.println(i);
}
```

Recall: Which loop always runs at least once? What is the difference between `break` and `continue`?

## Classes and objects

- A class is a blueprint.
- An object is an actual instance of a class.
- Fields store data.
- Methods define behavior.
- `new` creates an object.
- Each object normally has its own instance fields.

```java
class Student {
    String name;

    void sayName() {
        System.out.println(name);
    }
}

Student student = new Student();
student.name = "Ravi";
student.sayName();
```

## Arrays

- An array stores many values of the same type.
- Its size is fixed after creation.
- Index starts at `0`.

```java
int[] nums = {5, 6, 7};
int[] empty = new int[3];
System.out.println(nums[0]); // 5
```

### Multidimensional arrays

```java
int[][] nums = new int[3][4];
```

This has 3 inner arrays. Each inner array has 4 elements.

```java
for (int[] row : nums) {
    for (int value : row) {
        System.out.println(value);
    }
}
```

### Jagged arrays

```java
int[][] nums = new int[3][];
nums[0] = new int[3];
nums[1] = new int[4];
nums[2] = new int[2];
```

Recall: Can an array grow after creation? What is the first index? What is a jagged array?

## Strings

- `String` is immutable: its content cannot change.
- A change creates a new `String`.
- `StringBuilder` is mutable and is usually used for fast single-thread work.
- `StringBuffer` is mutable and synchronized, so it is thread-safe but usually slower.
- Their default capacity is commonly 16 characters.
- Use `.capacity()` to check capacity.

```java
String text = "Java";
text = text + " language"; // creates a new String

StringBuilder builder = new StringBuilder("Java");
builder.append(" language"); // changes the builder
```

Recall: Is `String` mutable? When would you choose `StringBuilder`?

## Encapsulation

- Encapsulation keeps data and its methods together.
- It protects data from unwanted direct access.
- Usually fields are `private`, and methods control access.

```java
class Account {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}
```

## `this` keyword

- `this` means the current object.
- It is useful when a field and parameter have the same name.
- It can call another method or constructor of the same object.

```java
class User {
    String name;

    User(String name) {
        this.name = name;
    }
}
```

Recall: Why is `this.name` needed in this constructor?

## Constructors

- A constructor runs when an object is created.
- Its name must match the class name.
- It has no return type, not even `void`.
- It sets the starting state of an object.
- It can receive parameters.
- If you write no constructor, Java may add a no-argument constructor.
- If you write any constructor, Java does not add one automatically.

```java
class User {
    String name;

    User() {
        name = "Unknown";
    }

    User(String name) {
        this.name = name;
    }
}

User first = new User();
User second = new User("Asha");
```

Recall: When does a constructor run? What is constructor overloading?

## `static` keyword

- `static` means the member belongs to the class, not to one object.
- One shared copy exists for a static field.
- Use `ClassName.member` to access a static member.
- A static method has no automatic `this` object.
- A static method can directly use static members.
- A static method cannot directly use instance fields or methods.
- A static block runs when the class is initialized.
- `main` is static because the JVM calls it without first creating an object.

```java
class Counter {
    static int total;
    int id;

    Counter(int id) {
        this.id = id;
        total++;
    }

    static int getTotal() {
        return total;
    }
}

new Counter(1);
new Counter(2);
System.out.println(Counter.total); // 2
```

Recall: Does every object get its own static field? Why cannot a static method directly use an instance field? Why is `main` static?

## Loading a class manually

- `Class.forName("package.ClassName")` loads a class by name.
- It can initialize the class and run its static block.

```java
Class.forName("com.example.Test");
```

## Inheritance

- Inheritance lets one class receive members from another class.
- Use `extends`.
- It represents an **is-a** relationship.
- It can reduce repeated code.
- A **has-a** relationship is usually represented by a field.

```java
class Animal {
    void eat() {
        System.out.println("Eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Barking");
    }
}
```

### `super()`

- A constructor calls a parent constructor directly or indirectly.
- If no constructor call is written, Java inserts `super()` first.
- `super()` calls the parent no-argument constructor.
- `super(value)` calls a matching parent constructor.
- A `super(...)` call must be first.

### `this()`

- `this(...)` calls another constructor in the same class.
- It must be the first statement.

```java
class Box {
    int size;

    Box() {
        this(10);
    }

    Box(int size) {
        this.size = size;
    }
}
```

- Every class extends `Object` directly or indirectly.

Recall: What is the difference between `super()` and `this()`? What is an is-a relationship?

## Method overriding

- A child class gives a new version of an inherited method.
- The method signature must match.
- Use `@Override` so the compiler checks it.
- The actual object decides which overridden method runs.

```java
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}
```

## Packages

- A package groups related classes.
- It avoids name conflicts and helps control access.
- `package` normally comes first.
- `import` lets you use a class without its full package name.

```java
package com.example;

import java.util.Scanner;
```

## Access modifiers

| Modifier | Same class | Same package | Child in another package | Other package |
|---|---|---|---|---|
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Yes, with restrictions | No |
| default | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

- No modifier means package-private/default access.
- `private` is the most restricted.
- `public` is the least restricted.
- A different-package child can use a protected member through inheritance, with special reference rules.

```java
class Parent {
    public int a = 1;
    protected int b = 2;
    int c = 3;          // default access
    private int d = 4;
}

class Child extends Parent {
    void show() {
        System.out.println(a); // public: yes
        System.out.println(b); // protected: yes
        System.out.println(c); // default: yes in same package
        // System.out.println(d); // private: no
    }
}
```

Recall: Which modifier would you use for a field that should be used only inside its class?

## Polymorphism

Polymorphism means one name can have different forms.

### Compile-time polymorphism

- Method overloading.
- Same method name, different parameter list.
- The compiler chooses the method.

```java
void print(int value) {}
void print(String value) {}
```

### Runtime polymorphism

- Method overriding.
- The JVM chooses the overridden method using the actual object.
- This is also called dynamic method dispatch.

```java
Animal animal = new Dog();
animal.sound(); // Bark
```

- The reference type controls which members are visible.
- The object type controls which overridden method runs.

Recall: What is the difference between overloading and overriding? In `Animal animal = new Dog()`, which is the reference type and which is the object type?

## `final` keyword

- A final variable cannot be assigned again.
- A final method cannot be overridden.
- A final class cannot be extended.

```java
final int DAYS = 7;

final class Utility {
}
```

## `Object` class

- `Object` is the parent of every normal Java class.
- Common methods include `toString()`, `equals()`, and `hashCode()`.
- Override `toString()` to control how an object is displayed.

```java
class User {
    String name;

    @Override
    public String toString() {
        return name;
    }
}
```

## Upcasting and downcasting

- Upcasting: a child object is stored in a parent reference.
- Upcasting is usually automatic and safe.

```java
Animal animal = new Dog();
```

- Downcasting: a parent reference is changed to a child reference.
- It needs an explicit cast.
- It is safe only when the object is really that child type.

```java
if (animal instanceof Dog) {
    Dog dog = (Dog) animal;
}
```

Recall: What is the risk of downcasting? What does `instanceof` check?

## Wrapper classes

- Wrapper classes represent primitive values as objects.
- Examples: `int` -> `Integer`, `double` -> `Double`, `boolean` -> `Boolean`.
- Collections such as `ArrayList` store objects, not primitives.

```java
int number = 7;
Integer objectNumber = number; // autoboxing
int value = objectNumber;       // auto-unboxing
```

- Boxing: primitive to wrapper object.
- Unboxing: wrapper object to primitive.
- Autoboxing and auto-unboxing happen automatically.

## Abstract classes and methods

- An abstract class cannot be directly instantiated.
- An abstract method has no body in the parent class.
- A concrete child must implement inherited abstract methods.
- An abstract class can also contain normal fields and methods.

```java
abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius = 2;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}
```

## Inner classes

- An inner class is a class inside another class.
- A non-static inner class belongs to an outer object.
- It can use members of the outer object.

```java
class Outer {
    class Inner {
    }
}

Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();
```

### Static nested class

- A static nested class belongs to the outer class, not to an outer object.
- It does not need an outer object.

```java
class Outer {
    static class Nested {
    }
}

Outer.Nested value = new Outer.Nested();
```

### Anonymous inner class

- It has no class name.
- It is declared and created at the same place.
- It is useful for a one-time implementation.

```java
Animal animal = new Animal() {
    @Override
    void sound() {
        System.out.println("Unknown sound");
    }
};
```

Recall: Does a non-static inner class need an outer object? Does a static nested class need one? Why is an anonymous class called anonymous?



## Interfaces

- An interface is a contract.
- A class uses `implements` to follow that contract.
- Interface methods without a body are public and abstract by default.
- Interface fields are public, static, and final by default.
- One class can implement more than one interface.
- An interface can extend another interface.
- An interface reference can point to an object of an implementing class.

```java
interface Printable {
    void print(); // public and abstract by default
}

interface Scannable {
    void scan();
}

class Machine implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("Printing");
    }

    @Override
    public void scan() {
        System.out.println("Scanning");
    }
}

Printable machine = new Machine();
machine.print();
```

### Types of interfaces

Normal interface:

```java
interface Vehicle {
    void start();
    void stop();
}
```

Functional interface / SAM:

- SAM means Single Abstract Method.
- It has exactly one abstract method.
- `@FunctionalInterface` asks the compiler to check this rule.

```java
@FunctionalInterface
interface Greeting {
    void say(String name);
}
```

Marker interface:

- It has no methods.
- It marks a class as having some special property.

```java
interface SafeToSave {
}

class Report implements SafeToSave {
}
```

Recall: What is the difference between `extends` and `implements`? Can a class implement two interfaces?

## Lambda expressions

- A lambda is a short way to write an implementation of a functional interface.
- It can be used only where a SAM/functional interface is expected.
- The arrow is `->`.
- The left side has parameters. The right side has the action.

```java
@FunctionalInterface
interface Printer {
    void print(String text);
}

Printer printer = text -> System.out.println(text);
printer.print("Hello");
```

With a return value:

```java
@FunctionalInterface
interface Adder {
    int add(int a, int b);
}

Adder adder = (a, b) -> a + b;
System.out.println(adder.add(2, 3)); // 5
```

The same idea with an anonymous inner class is longer:

```java
Adder adder = new Adder() {
    @Override
    public int add(int a, int b) {
        return a + b;
    }
};
```

Recall: Why can the `Printer` interface use a lambda? What does the arrow separate?

## Enums

- An enum contains a fixed set of named constants.
- Each constant is an object of the enum type.
- Enum constants are normally written in uppercase.
- Use `.values()` to get all constants.
- Use `.ordinal()` to get the position, starting at `0`.
- An enum can be used in a `switch`.
- An enum can have fields, methods, and a constructor.
- Enum constants cannot be extended like normal classes.

```java
enum Day {
    MONDAY, TUESDAY, WEDNESDAY
}

Day today = Day.MONDAY;
System.out.println(today);           // MONDAY
System.out.println(today.ordinal()); // 0

for (Day day : Day.values()) {
    System.out.println(day);
}

switch (today) {
    case MONDAY -> System.out.println("Start");
    case TUESDAY -> System.out.println("Continue");
    case WEDNESDAY -> System.out.println("Middle");
}
```

Enum with a constructor:

```java
enum Level {
    LOW(1), HIGH(2);

    private final int number;

    Level(int number) {
        this.number = number;
    }

    int getNumber() {
        return number;
    }
}

System.out.println(Level.HIGH.getNumber()); // 2
```

Recall: Why use an enum instead of plain strings? What does `.values()` return?

## Annotations

- An annotation is metadata about code.
- It gives extra information to the compiler or tools.
- It usually starts with `@`.
- `@Override` asks the compiler to check an override.
- `@Deprecated` warns that an old item should not normally be used.
- Frameworks use annotations heavily.

```java
class Parent {
    void show() {
    }
}

class Child extends Parent {
    @Override
    void show() {
    }

    @Deprecated
    void oldMethod() {
    }
}
```

Recall: Is an annotation the same as a method? What does `@Override` check?

## Exceptions

- A compile-time error stops code from compiling.
- A runtime error happens while the program is running.
- A logical error lets the program run but gives the wrong result.
- An exception is an object that represents a problem during execution.
- We can handle exceptions; we do not normally handle serious `Error` objects.
- Put risky code in `try`.
- Handle the problem in `catch`.
- `finally` runs after `try`/`catch`, normally whether an exception happened or not.

```java
try {
    int result = 10 / 0;
    System.out.println(result);
} catch (ArithmeticException e) {
    System.out.println("Cannot divide by zero");
} finally {
    System.out.println("Finished");
}
```

### Common exception classes

```java
int[] numbers = {1, 2};

try {
    System.out.println(numbers[5]);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Index is outside the array");
}

try {
    String value = null;
    System.out.println(value.length());
} catch (NullPointerException e) {
    System.out.println("Value is null");
}
```

### Exception hierarchy

```text
Object
└── Throwable
    ├── Error
    └── Exception
        ├── RuntimeException     (unchecked)
        │   ├── ArithmeticException
        │   ├── NullPointerException
        │   └── ArrayIndexOutOfBoundsException
        ├── IOException          (checked)
        └── SQLException         (checked)
```

- Unchecked exceptions extend `RuntimeException`.
- Checked exceptions are checked by the compiler.
- A parent `catch` must come after a child `catch`.

```java
try {
    int value = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Arithmetic problem");
} catch (Exception e) {
    System.out.println("Other exception");
}
```

Recall: What is the difference between a compile-time error and an exception? Why must the general `Exception` catch come last?

### `throw` keyword

- `throw` manually creates or sends one exception.
- It is used inside a method or block.

```java
static void checkAge(int age) {
    if (age < 18) {
        throw new IllegalArgumentException("Age is too small");
    }
    System.out.println("Allowed");
}

try {
    checkAge(15);
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

### Custom exceptions

- A custom exception is an exception class made for your own problem.
- It can extend `Exception` for a checked exception.
- It can extend `RuntimeException` for an unchecked exception.

```java
class InvalidAmountException extends Exception {
    InvalidAmountException(String message) {
        super(message);
    }
}

static void withdraw(double amount) throws InvalidAmountException {
    if (amount <= 0) {
        throw new InvalidAmountException("Amount must be positive");
    }
}
```

### `throws` keyword

- `throws` appears in a method declaration.
- It tells the caller that the method may pass an exception to it.
- The caller must handle it or declare it too.

```java
static void readData() throws java.io.IOException {
    throw new java.io.IOException("File problem");
}

try {
    readData();
} catch (java.io.IOException e) {
    System.out.println("Handled by the caller");
}
```

Recall: What is the difference between `throw` and `throws`?

## Input and output (I/O)

- I/O means input and output.
- Input reads data into the program.
- Output sends data out of the program.
- `Scanner` is a simple choice for keyboard input.
- `BufferedReader` reads text efficiently from a character stream.

### `Scanner`

```java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);
System.out.print("Enter your name: ");
String name = scanner.nextLine();
System.out.println("Hello " + name);
scanner.close();
```

### `BufferedReader`

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

BufferedReader reader = new BufferedReader(
    new InputStreamReader(System.in)
);
String line = reader.readLine();
System.out.println(line);
```

Recall: Which class is simpler for keyboard input? Why can `readLine()` need exception handling?

## Try-with-resources

- A resource is something that should be closed, such as a file or scanner.
- Try-with-resources closes the resource automatically.
- The resource must implement `AutoCloseable`.
- It often removes the need for a manual `finally` block.

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
    String line = reader.readLine();
    System.out.println(line);
} catch (IOException e) {
    System.out.println("Could not read the file");
}
```

The reader is closed automatically when the `try` block ends.

Recall: What does try-with-resources close for you? Why is this safer than forgetting to close a file?

## Revision method

For every new topic:

1. Read the topic once.
2. Close the notes.
3. Answer the recall questions.
4. Write or predict one tiny example.
5. Check the notes and fix only what you missed.

Review after:

```text
1 day -> 3 days -> 7 days -> 14 days -> 30 days
```

Revise confusing pairs together:

- `static` vs instance members
- `this()` vs `super()`
- overloading vs overriding
- upcasting vs downcasting
- `String` vs `StringBuilder` vs `StringBuffer`
- abstract class vs concrete class
- abstract class vs interface
- `throw` vs `throws`

