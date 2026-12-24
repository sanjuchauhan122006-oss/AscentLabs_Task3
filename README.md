# Task 3 - Campus Club Manager

This is my third task for the Java Programming Internship at Ascent Labs.

## About the Project

This project is a simple campus club management program using Java. It displays the names, roles, responsibilities and permissions of different club members.

## Logic Used

I created a parent class called Member and three child classes called President, Treasurer and Volunteer. Each child class has different responsibilities and permissions.

In the main method, I created objects of these classes and called their display methods to print member details.

## Concepts Used and Their Implementation

### 1. Classes and Objects
I created four classes: Member, President, Treasurer and Volunteer. I created objects p, t and v to represent different club members.

### 2. Inheritance
I used inheritance to access the properties and methods of the Member class in the child classes.

Example: `class President extends Member`

### 3. Constructors
I used constructors to initialize the name of each club member when an object is created.

Example: `President(String name)`

### 4. Method Overriding
I used the display() method in both the parent and child classes. Each child class has its own implementation to display different roles, responsibilities and permissions.

### 5. this Keyword
I used the this keyword to differentiate the instance variable from the constructor parameter.

Example: `this.name = name;`

### 6. super Keyword
I used super(name) to call the parent class constructor and super.display() to call the parent class display method.

### 7. extends Keyword
I used the extends keyword to establish an inheritance relationship between the Member class and its child classes.

## Tools Used

- Java
- Visual Studio Code
- Git and GitHub

## What I Learned

Through this task, I understood how inheritance, constructors and method overriding work together. I also learned how OOP concepts help reduce code repetition and organize a program.

## Future Improvements

- Accept member details from the user.
- Allow adding and removing club members.
- Implement actual role-based permissions instead of only displaying them.

## Developed By

Sanju Chauhan