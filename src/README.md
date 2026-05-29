# Employee Payroll System

## Project Description

The Employee Payroll System is a simple console-based Java application developed to demonstrate the core Object-Oriented Programming (OOP) concepts in Java.

The system manages different types of employees and calculates their monthly salaries using inheritance and polymorphism.

This project demonstrates:

* Classes and Objects
* Encapsulation
* Inheritance
* Polymorphism (Method Overriding and Method Overloading)

---

# Features

* Store employee information
* Calculate monthly payroll
* Support multiple employee types
* Display employee details
* Demonstrate runtime polymorphism
* Demonstrate compile-time polymorphism

---

# Project Structure

```text
PayrollSystem/
│
├── Employee.java
├── FullTimeEmployee.java
├── PartTimeEmployee.java
├── PayrollDemo.java
└── README.md
```

---

# OOP Concepts Demonstrated

## 1. Classes and Objects

### Files:

* Employee.java
* FullTimeEmployee.java
* PartTimeEmployee.java
* PayrollDemo.java

### Description:

Classes are used to model employees in the payroll system. Objects are created in `PayrollDemo.java`.

### Example:

```java
Employee emp1 = new FullTimeEmployee(
        "E001", "Alice Chen", "Engineering", 5000.0);
```

---

## 2. Encapsulation

### File:

* Employee.java

### Description:

Private fields are used to protect employee data. Public getters and setters provide controlled access.

### Example:

```java
private String name;

public String getName() {
    return name;
}

public void setName(String name) {
    if(name != null && !name.trim().isEmpty()) {
        this.name = name;
    }
}
```

---

## 3. Inheritance

### Files:

* FullTimeEmployee.java
* PartTimeEmployee.java

### Description:

The subclasses inherit fields and methods from the `Employee` superclass.

### Example:

```java
class FullTimeEmployee extends Employee
```

```java
class PartTimeEmployee extends Employee
```

---

## 4. Polymorphism

### A. Method Overriding (Runtime Polymorphism)

### Files:

* FullTimeEmployee.java
* PartTimeEmployee.java

### Description:

The subclasses override the `calculateMonthlyPay()` and `displayInfo()` methods.

### Example:

```java
@Override
public double calculateMonthlyPay() {
    return hoursWorked * hourlyRate;
}
```

---

### B. Method Overloading (Compile-Time Polymorphism)

### File:

* Employee.java

### Description:

The `displayInfo()` method is overloaded with different parameter lists.

### Example:

```java
public void displayInfo()
```

```java
public void displayInfo(String label)
```

---

### C. Dynamic Polymorphism

### File:

* PayrollDemo.java

### Description:

Superclass references are used to store subclass objects dynamically.

### Example:

```java
Employee[] employees = {emp1, emp2, emp3};

for (Employee e : employees) {
    e.displayInfo();
}
```

---




```

---

# Sample Output

```text
========== PAYROLL SYSTEM ==========

--- All Employees ---

Full-Time
ID: E001
Name: Alice Chen
Department: Engineering

PART TIME
ID: E002
Name: Bob Rivera
Department: Support
Hourly Rate: 20.0
Hours Worked: 80
Calculated Pay 1600.0

--- Monthly Payroll ---

Alice Chen: $5000.0
Bob Rivera: $1600.0

TOTAL PAYROLL: $10800.0
```

---

# Developers

* Kalkidan:

    * Employee.java
    * FullTimeEmployee.java

* Michael:

    * PartTimeEmployee.java
    * PayrollDemo.java

---

# Conclusion

This project successfully demonstrates the core OOP principles in Java through a practical Employee Payroll System. The use of encapsulation, inheritance, polymorphism, classes, and objects provides a strong foundation for understanding Object-Oriented Programming concepts.
