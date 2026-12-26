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

