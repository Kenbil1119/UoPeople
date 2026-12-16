# Introduction to Java - Unit 5

<details align="right">
  <summary>Course Info</summary>

  <p><b>Major:</b> BSCS</p>
  <p><b>Course Code:</b> CS 1102-01</p>
  <p><b>Instructor:</b> Amer Al-Rahayfeh</p>
  <p><b>Academic Year:</b> 2026/2027</p>
</details>

## Vehicle Management System

This directory contains a Java console application that stores and displays information for cars and motorbikes. The project demonstrates Java classes, inheritance, composition, collections, and method overriding.

| File | Class | Role |
|:---|:---|:---|
| `Vehicle.java` | `Vehicle` | Stores the brand, model, and manufacturing year. |
| `Car.java` | `Car` | Stores car engine type and engine model details. |
| `Motorbike.java` | `Motorbike` | Stores motorbike engine type, engine model, and bike class details. |
| `VehicleMain.java` | `VehicleMain` | Creates the vehicle list and prints all records. |

## Object Model

### `Vehicle`

`Vehicle` represents a vehicle and contains:

- `brand`: `String`
- `model`: `String`
- `year`: `int`
- `Vehicle(String brand, String model, int year)`: initializes the fields
- `Vehicle()`: creates an empty vehicle
- `showDetails()`: prints the brand, model, and year

### `Car`

`Car` is a class that contains a `Vehicle` object and car-specific information:

- `engineType`: private `String`
- `engineModel`: private `String`
- `setEngineType()` and `getEngineType()`
- `setEngineModel()` and `getEngineModel()`
- `showDetails()`: prints the car heading, base vehicle details, and engine information

### `Motorbike`

`Motorbike` is a class that contains a `Vehicle` object and motorbike-specific information:

- `engineType`: private `String`
- `engineModel`: private `String`
- `bikeClass`: private `String`
- Getter methods for all three fields
- `showDetails()`: prints the motorbike heading, base vehicle details, and engine and bike-class information

## Vehicle Records

`VehicleMain` creates an `ArrayList<Vehicle>` containing nine entries:

- Five cars: Toyota Camry, Tesla Model 3, Honda Civic, Mercedes-Benz C300, and BMW 3 Series
- Four motorbikes: Honda CBR1000RR-R Fireblade, Yamaha MT-09, Kawasaki Ninja ZX-10R, and BMW R 1300 GS

The list is divided into two ranges for display: entries 0–4 are cars, and entries 5–8 are motorbikes.

## How to Compile and Run

```bash
cd UoPeople/CS_1102-01/unit-5
javac Vehicle.java Car.java Motorbike.java VehicleMain.java
java VehicleMain
```

The program prints five car records followed by four motorbike records, including the brand, model, year, engine details, and bike class.

## System Requirements

- Java Development Kit (JDK) 8 or later
- A terminal or Java-compatible IDE

## Directory Contents

```text
unit-5/
|-- Vehicle.java
|-- Car.java
|-- Motorbike.java
|-- VehicleMain.java
|-- README.md
|-- VehicleMain.class
|-- Vehicle.class
|-- Car.class
`-- Motorbike.class
```

---

Author: [Usman Saheed (kenbil)](https://github.com/kenbil1119)
