# Core Java

### How java works, internals of jvm

### Datatypes

### Operators

- arithmetic and logical

### Conditional Statements

### Loops

### Class And Obj

### Array

```java
int num[]={5,6,7}; //when you know the elements
int numnew[]=new int[3]; //when you dont know the elements
```

```java
//multidimensional array
int nums[][]=new int[3][4]; //nums array contains 3 internal arrays each having 4 elements
```

- enhanced for loop :
```java
for(int n[]:nums){}
```
- jagged array:
```java
int nums[][]=new int[3][];
nums[0]=new int[3]; // specifying the size of first array of nums
nums[1]=new int[4]; // specifying the size of second array of nums
nums[2]=new int[2]; // specifying the size of third array of nums
```

### Strings

- mutable vs immutable
- StringBuffer and StringBuilder
- stringbuffer has a buffersize of 16 bytes
- one can use the .capacity() method to check the size
- stringbuffer is thread safe and stringbuilder isnt

### Encapsulation

- public and private 

### this keyword

this refers to the current object which is calling the method, that's all, we dont need to separately pass teh object to the method rather we directly use "this"


### Constructors

when an object is created, all fields in heap memory will be 0 or null, weuse constructors to set the value during object creation

constructor name shall be the same as name of class
a constructor looks exact;ly like a method, with teh different that you dont mention type of data to be returned (a constructor never returns anything)

everytime you create an object, the constructor is called automatically, you dont need to explicitly call constructor in main unlike methods 

a constructor which accepts a parameter (this constructor will be called when an object is created with parameters passed during creation) is called a parameterised constructor

### static keyword

- vars, methods, the static block


#### loading a class manually using class class feature

### Inheritance

- is, has
- reduces redundancy
- extends keyword

In java, by default, every constructor has a method, even if not explicitly written o rmentioned in code, it executes first, even if you dont want it to, that's the 'super()' method.

super()= call default constructor of super class
if parameter is explicitly mentioned in a super method, then the parameterised constructor of super class will be called instead of default 


eevery class in java extends the object class, even if you dont mention it, so basically 'object' class is the default superclass for every class you create

Another method we have is 'this()', if we use this() we can call the default method of same class instead of superclass

### Method overriding

- @Override

### Packages

- package keyword
- import package.class

### Access Modifiers

- public, private, protected, 
- no need to explicitly mention public when vars are in same package

| Accessibility | `public` | `protected` | `default` | `private` |
|---|:---:|:---:|:---:|:---:|
| Same class | Yes | Yes | Yes | Yes |
| Same package subclass | Yes | Yes | Yes | No |
| Same package non-subclass | Yes | Yes | Yes | No |
| Different package subclass | Yes | Yes* | No | No |
| Different package non-subclass | Yes | No | No | No |

- `protected` – Accessible within the same package and in subclasses outside the package.

*Note: Protected members in a different-package subclass have additional inherithat calls this("Generic", 8);.tance/reference restrictions.*


### Polymorphism

- compiletime polymorphism [early binding] ,e.g: overloading 
- runtime polymorphism [late binding] ,e.g: override
- dynamic method dispatch 
- type can be parent while object being created  of child, e.g: 
```java
A obj1=new B();
```

### final keyword

- can be used with variable, method, class
- can be used to stop inheritance and method overriding (when used with a class or method)

### Object class

### Upcasting & Downcasting

### Wrapper Class

- there are certain frameworks which only accepts objects as data instead of usual primitive datatypes, that's where wrapper classes helps
- for every primitive datatype, we have a class
- boxing: process of assigning primitive datatype value to  a primitive object type, e.g:
```java
int num=7;
Integer num1=num; //boxing
```

- boxing, unboxing, autoboxing, autounboxing

### Abstract Keyword

- cant create object of abstract class
- necessary to implement those methods in child (non-abstract) classes/concrete class, which are abstract in parent class 

### Inner class

- a class inside a class
- requires object of the outer class to create objct of inner class, e.g:
```java
A obj=new A();
A.B obj1=obj.new B(); //here B is the inner class in A
```

- only inner class can be static in case of multiple classes 

#### Anonymous Inner Class

- no class kyword, no name
- directly created during object creation

### Interfaces
 
- interfaces acts as replacements for abstact classes 
- method of an interface doesnt need the 'public' and 'abstract' keyword cuz by default every methof of an interface is public and abstract
- for using an abstract class and implementing its methods in a class, weve always used inheritance (using the 'extends' keyword), in case of interfaces, we use the 'implements' keyword
- all variables declared inside an interface will be final and static by default
- a single class can implement multiple interfaces e.g:
```java
class B implements A,X{}
```
- polymorphism works with interfaces as well, an interface can extend anotehr interface

#### Types of interfaces

- normal : contains multiple methods
- functional/SAM (single abstract method) : contains only one method; uses annotation "@FunctionalInterface"
- marker : contains no methods

#### Lambda Expressions

- can only be used with SAMs/functional interfaces
- basically simplying the anonymous inner class
- lambda: "->"
- when theres a single expression, we can reduce the code to even a single line, e.g:
```java
A obj=()->System.out.println("abc");
//or:
A obj=(int i)->System.out.println("abc");
```
- lambda with "return"

### enums

- i dont clearly understand this, will require a code example
- enum keyword
- named constants, all objects of an enum are by default constants, named constants
- use of ".ordinal()" and ".values()"
- conditional statements can be used with enum
- an enum is a class but inheritance isnt supported for enums
- wecan create a constructor inside an enum

### Annotations

- a supplement to the compiler
- a.k.a. metadata of code 
- used heavily when working with frameworks
- e.g: @Override, @Deprecated


### Exceptions

#### Type of  errors

- compile time
- runtime
- logical

Runtime errors are called exceptions. A runtime error when not handled properly can crash an application (something which we don't want in a critical software), i.e. handling exceptions is very important
- a statement can be normal or critical, critical statements are the ones having high probability to throw an exception/runtime error. We put such critical statements in a special 'try-catch' block to handle the exception.
- an exception is returned as an object so the catch block will have to accept an object as the parameter, an object of class 'Exception'

- Exception example classes: ArrayIndexOutOfBoundsException, ArithmeticException, etc.
- Parent exception catch block shall be the last catch block if there exists multiple catch blocks.
- Hierarchy:

```mermaid
  flowchart TD
  Object --> Throwable
  Throwable --> Error
  Throwable --> Exception

  subgraph Errors [" "]
  Error --> ThreadDeath
  Error --> VirtualMachineError["Virtual Machine Error"]
  Error --> IOError
  VirtualMachineError --> OutOfMemory["Out of Memory"]
  end

  subgraph Runtime ["Unchecked Exception"]
  RuntimeException --> Arithmetic["Arithmetic"]
  RuntimeException --> ArrayIndex["Array Index"]
  RuntimeException --> NullPointer["Null Pointer"]
  end

  subgraph Checked [" "]
  SQLException
  IOException
  end

  Exception --> RuntimeException
  Exception --> SQLException
  Exception --> IOException
```

- we cant handle errors, but we can handle exceptions
- all runtime exceptions are called uncheccked exceptions and rest categories of exceptions are called checked exceptions

#### throw keyword

- throw and throws are two different keywords
- throw is used to generate an exception, or "throw an exception", by calling the catch block exception class

e.g:
```java
public class Demo {
    public static void main(String a[]) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j == 0)
                throw new ArithmeticException();
        }
        catch (ArithmeticException e) {
            j = 18 / 1;
            System.out.println("thats the default output");
        }
        catch (Exception e) {
            System.out.println("Something Went wrong.." + e);
        }

        System.out.println(j);
    }
}
```

#### Custom Exceptions

#### throws keyword

- to duck the exception by making other classes handle the exception instead of the class which originally has the critical statement of exception 

### I/O

- import java.io.BufferedReader;
import java.io.IOException;
- use the special 'BufferedReader' class.
- BufferedReader is shit, dont use(but we'll still have to learn thsi shit cuz its used for reading files and databases as well), need a better method, better method is 'Scanner'

### try with resources

- 'finally' block
- try with resources is a special advanced concepts introduced in later java versions in which one doesnt even need to use the finally block and the resource will be closed automatically 

resume from 10:18