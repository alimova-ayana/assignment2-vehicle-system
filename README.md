# Assignment 2: Vehicle management system

## A. Project overview

I created the program in Java using object-oriented programming. The program stores data on different modes of transport and their drivers. It can start and stop engines. It also provides information about each object. In development, I used abstraction, inheritance, composition and aggregation. I also used cycles and null validation. 

## B. Description of classes

The abstract class Vehicle stores general information about transport. The fields brand, year and driver are responsible for data storage. The constructor sets these values. There are abstract methods startEngine and stopEngine in the class. There is also a concrete displayInfo method. It prints the brand and year.

Car, Motorcycle and Truck classes extend Vehicle. They add their fields. These are doors, fuelType, hasSidecar, capacity and numAxles. The constructors in them call super with brand and year. They override startEngine and stopEngine for each vehicle type.

The Driver class stores the name and a license number. The displayDriverInfo method prints this data. The field driver in Vehicle links a vehicle to a driver. Each vehicle has a driver as a composition. One driver can be assigned to several vehicles as aggregation. 

For access modifiers, protected gives access to subclasses. The private modifier hides internal fields. Default access lets only classes in the same folder see the field or method.A public modifier is needed for basic methods and classes.

## C. How to compile and run 

1. Open a terminal and navigate to the src/ directory:
   ```bash
   cd src
2. Compile all Java source files:
   ```bash
   javac *.java
3. Run the main driver program:
   ```bash
   java Main

## D. Screenshots 

![Program Output](docs/screenshots/output.png)

## E. Reflection

Inheritance made the structure much simpler. I did not repeat shared fields and basic output in every class. Constructor chaining with super kept setup consistent. Method overriding helped customize behavior.
Access modifiers brought some challenges. It was hard to remember which file can see what. I had to check getters, setters, and empty values.