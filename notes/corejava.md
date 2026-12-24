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

*Note: Protected members in a different-package subclass have additional inheritance/reference restrictions.*