# Vehicle Management System

## Project Overview
This Java program manages three types of vehicles (car, motorcycle, truck) and their drivers.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Composition and aggregation:** each vehicle has a `Driver` field (has-a relationship). Drivers are created in `Main`, exist independently and can be shared by several vehicles, which is aggregation.
- **Abstraction:** `Vehicle` is an abstract class with abstract methods.

## Class Hierarchy
- `Vehicle` (abstract superclass): fields `brand`, `year`, `driver`
  - `Car`: `doors`, `fuelType`
  - `Motorcycle`: `hasSidecar`
  - `Truck`: `capacity`, `numAxles`

**Overridden methods:** each subclass overrides `startEngine()` and `stopEngine()` to print its own message.

**Access modifiers:**
- `private`: subclass fields, `driver`, and fields of `Driver`
- `protected`: `brand` and `year`, so subclasses can use them
- default: `displayDriverInfo()`, visible only in the same package
- `public`: constructors and other methods

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshots
![Program output](docs/screenshots/output.png)

## Reflection
Inheritance made the design simpler because `brand`, `year` and `displayInfo()` are written only once in `Vehicle`. Method overriding let each vehicle start and stop in its own way, while the loop in `Main` calls the same methods for all of them.

The difficult part was choosing access modifiers. With `private`, subclasses could not use `brand` directly, so I used `protected`. The default level has no keyword, and it works only inside the same package.