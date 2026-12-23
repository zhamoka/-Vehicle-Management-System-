Vehicle Management System


1- Project Overview

In this project, I created a small program in Java to manage vehicles. I made different classes for vehicles and drivers. A user can create a car, a motorcycle, or a truck, assign a driver to each, and then print their details. The program uses inheritance, so cars, motorcycles, and trucks share common features from a parent class called Vehicle.

2 - Class Hierarchy

There are six classes in the project:
\
Vehicle – an abstract parent class. It has common fields like brand and year, and methods like startEngine(), stopEngine(), and displayInfo().\
Car – a subclass of Vehicle for cars. It has extra fields doors and fuelType.\
Motorcycle – a subclass of Vehicle for motorcycles. It has a field hasSidecar.\
Truck – a subclass of Vehicle for trucks. It has fields capacity and numAxles.\
Driver – a separate class to store driver information (name and licenseNumber).\
Main – contains the main method that runs the program.\
The Car, Motorcycle, and Truck classes use inheritance (extends Vehicle) to reuse the code from Vehicle.\
3-Method Overriding\
The Car, Motorcycle, and Truck classes override some methods from Vehicle:

startEngine() – each class prints a different message (like "Car engine started" or "Motorcycle engine started").\
stopEngine() – each class prints a stop message.\
displayInfo() – each subclass adds its own details (like doors or capacity) after calling the parent method.\

4-Access Modifiers\
The project uses different access modifiers:\
public – allows methods and classes to be accessed from other classes.\
protected – allows subclasses to access the brand and year fields.\
private – protects fields such as driver, doors, and fuelType.\
Screenshots

![Program Output](docs/output.png)
![Program Output](docs/output2.png)
![Program Output](docs/output3.png)

5- How to Run the Program\
1.Open the project in IntelliJ IDEA.\
2.Make sure Java JDK is installed.\
3.Open Main.java.\
4.Click the Run button.\
cd src
javac *.java
java Main\
5.The program will print the vehicle and driver information to the console.\
Reflection\
Working on this project helped me learn how inheritance works in Java. I practiced making an abstract class (Vehicle) and subclasses (Car, Motorcycle, Truck). I also learned about method overriding with startEngine(), stopEngine(), and displayInfo(). Using an array of Vehicle objects and a loop in Main helped me see how to handle multiple objects. I learned how to use super to call the parent class constructor and methods. Finally, assigning Driver objects to vehicles showed me how to link different classes together (composition/aggregation).
