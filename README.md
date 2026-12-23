# Assignment 2: Vehicle Management System

## Project Overview

This is a Java program for managing different types of vehicles. It uses inheritance, abstraction, and method overriding.
`Vehicle` is an abstract superclass. `Car`, `Motorcycle`, and `Truck` extend it and provide their own implementations of `startEngine()` and `stopEngine()`. Each vehicle stores a reference to a `Driver` object. A driver can be assigned to more than one vehicle.

## Classes

- `Vehicle` is the abstract parent class. It contains the brand and year fields, the `displayInfo()` method, and the abstract methods `startEngine()` and `stopEngine()`.
- `Car` extends `Vehicle` and has the number of doors and fuel type.
- `Motorcycle` extends `Vehicle` and has a `hasSidecar` field.
- `Truck` extends `Vehicle` and has its capacity and number of axles.
- `Driver` stores the driver's name and license number.
- `Main` creates the objects, assigns drivers, and stores the vehicles in a `Vehicle` array.

The three subclasses use `super()` to call the parent constructor (Vehicle). They override the engine methods to display different messages. They also override `displayInfo()` to show their own fields.

## Access Modifiers

The `brand` and `year` fields in `Vehicle` are `protected`, so its subclasses can access them. The other fields are `private`. The `assignDriver()` method has default access, which means it can be used by classes in the same package. Constructors and methods that are used by other classes are `public`.

## Driver and Vehicle Relationship

Each vehicle has a reference to a `Driver` object. In `Main`, Arman is assigned to the car and the truck, so the same Driver object is used by two vehicles. This demonstrates aggregation.


## How to Compile and Run

```bash
javac *.java
java Main
```

## Screenshots

Screenshot of the program output is added to the `docs/screenshots` folder. It shows the information for all three vehicles and their drivers as required by the assignment.
![Program output](docs/screenshots/program_output.png)

## Reflection

Inheritance helped me avoid writing the same fields and methods in all three vehicle classes. I put the common information in the `Vehicle` class, and the other classes extend it. The `super()` keyword calls the constructor of the parent class.

Method overriding allows each type of vehicle to display its own engine messages and information. I used `protected` for the fields that subclasses need to access and `private` for fields that should only be accessed inside their own classes. The default access modifier on `assignDriver()` allows it to be used within the same package. One challenge I faced was probably choosing private or public for access modifiers.
