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


## OOP

### Inheritance