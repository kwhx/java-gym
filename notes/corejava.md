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

5:05