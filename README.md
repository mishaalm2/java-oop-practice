# java-oop-practice

Each folder is a small set of classes that shows one OOP idea.

## product-cost

Product with price and quantity.

| File | What it does |
|---|---|
| [`Product.java`](product-cost/Product.java) | Calculates the total cost of a product |
| [`ProductDemo.java`](product-cost/ProductDemo.java) | Prints the product total |

## triangle-area

Triangle class.

| File | What it does |
|---|---|
| [`Triangle.java`](triangle-area/Triangle.java) | Calculates the area of a triangle |
| [`TriangleTest.java`](triangle-area/TriangleTest.java) | Tests the area |

## pet-info

Pet class.

| File | What it does |
|---|---|
| [`Pet.java`](pet-info/Pet.java) | Stores a name, weight and age |
| [`PetTest.java`](pet-info/PetTest.java) | Prints two pets |

## employee-info

Employee class.

| File | What it does |
|---|---|
| [`Employee.java`](employee-info/Employee.java) | Stores and prints employee data |
| [`EmployeeTest.java`](employee-info/EmployeeTest.java) | Creates and prints an employee |

## salary-check

Rejects a negative salary.

| File | What it does |
|---|---|
| [`SalaryEmployee.java`](salary-check/SalaryEmployee.java) | Employee that refuses a negative salary |
| [`SalaryEmployeeTest.java`](salary-check/SalaryEmployeeTest.java) | Tests the salary check |

## rectangle

Rectangle class with validation.

| File | What it does |
|---|---|
| [`Rectangle.java`](rectangle/Rectangle.java) | Calculates an area and rejects negative sizes |
| [`RectangleDemo.java`](rectangle/RectangleDemo.java) | Prints length, width and area |

## date-and-time

Validated date and time class.

| File | What it does |
|---|---|
| [`DateAndTime.java`](date-and-time/DateAndTime.java) | Checks and formats a date and time |
| [`DateAndTimeTest.java`](date-and-time/DateAndTimeTest.java) | Reads a date and prints it |

## graded-activities

Inheritance with different grading rules.

| File | What it does |
|---|---|
| [`GradedActivity.java`](graded-activities/GradedActivity.java) | Turns a score into a letter grade |
| [`PassFailActivity.java`](graded-activities/PassFailActivity.java) | Grades with pass or fail |
| [`BonusActivity.java`](graded-activities/BonusActivity.java) | Adds bonus points |
| [`GradedActivityDemo.java`](graded-activities/GradedActivityDemo.java) | Runs the grading rules |
| [`AttendanceActivity.java`](graded-activities/AttendanceActivity.java) | Takes points off for missed days |
| [`AttendanceDemo.java`](graded-activities/AttendanceDemo.java) | Shows the attendance score |

## constructor-order

Which constructor runs first.

| File | What it does |
|---|---|
| [`ParentClass.java`](constructor-order/ParentClass.java) | Parent constructor |
| [`ChildClass.java`](constructor-order/ChildClass.java) | Child constructor |
| [`ConstructorOrderDemo.java`](constructor-order/ConstructorOrderDemo.java) | Shows the order |

## method-overriding

Calling the overridden method.

| File | What it does |
|---|---|
| [`SuperClass.java`](method-overriding/SuperClass.java) | Parent display method |
| [`SubClass.java`](method-overriding/SubClass.java) | Child display method |
| [`OverridingDemo.java`](method-overriding/OverridingDemo.java) | Calls the child version |

## zoo

Abstract class and casting.

| File | What it does |
|---|---|
| [`Animal.java`](zoo/Animal.java) | Abstract animal |
| [`Cat.java`](zoo/Cat.java) | Cat sounds and actions |
| [`Dog.java`](zoo/Dog.java) | Dog sounds and actions |
| [`Zoo.java`](zoo/Zoo.java) | Polymorphic calls on animals |

## people-and-managers

Person, employee and manager.

| File | What it does |
|---|---|
| [`Person.java`](people-and-managers/Person.java) | Base person |
| [`Employee.java`](people-and-managers/Employee.java) | Person with a salary |
| [`Manager.java`](people-and-managers/Manager.java) | Manager who gives raises |
| [`StaffDemo.java`](people-and-managers/StaffDemo.java) | Prints staff and gives a raise |

## drawable-shapes

Abstract shape and an interface.

| File | What it does |
|---|---|
| [`Shape.java`](drawable-shapes/Shape.java) | Abstract shape |
| [`Drawable.java`](drawable-shapes/Drawable.java) | Interface for drawing |
| [`Circle.java`](drawable-shapes/Circle.java) | Circle area |
| [`Rectangle.java`](drawable-shapes/Rectangle.java) | Rectangle area |
| [`Triangle.java`](drawable-shapes/Triangle.java) | Triangle area |
| [`PolymorphismDemo.java`](drawable-shapes/PolymorphismDemo.java) | Draws and measures every shape |

## exception-handling

try, catch and finally.

| File | What it does |
|---|---|
| [`ArrayBoundsHandler.java`](exception-handling/ArrayBoundsHandler.java) | Catches a wrong array index |
| [`MultiExceptionHandler.java`](exception-handling/MultiExceptionHandler.java) | Handles several exceptions and finally |

## employee-payroll

Payable interface with a manager bonus.

| File | What it does |
|---|---|
| [`Employee.java`](employee-payroll/Employee.java) | Employee with a yearly salary |
| [`Manager.java`](employee-payroll/Manager.java) | Manager with a project bonus |
| [`Payable.java`](employee-payroll/Payable.java) | Interface for bonus and display |
| [`PayrollDemo.java`](employee-payroll/PayrollDemo.java) | Prints the salary and bonus |

## students-and-colleges

Inheritance, copy constructor and equals.

| File | What it does |
|---|---|
| [`College.java`](students-and-colleges/College.java) | College with a copy constructor |
| [`Person.java`](students-and-colleges/Person.java) | Base person |
| [`Student.java`](students-and-colleges/Student.java) | Student with a college and equals |
| [`StudentDemo.java`](students-and-colleges/StudentDemo.java) | Compares two students |

## notifications

Overriding send() in three levels.

| File | What it does |
|---|---|
| [`Notification.java`](notifications/Notification.java) | Base message |
| [`EmailNotification.java`](notifications/EmailNotification.java) | Sends to an email address |
| [`SecureEmailNotification.java`](notifications/SecureEmailNotification.java) | Adds an encrypted flag |
| [`NotificationDemo.java`](notifications/NotificationDemo.java) | Sends all three types |
| [`MessageFormatter.java`](notifications/MessageFormatter.java) | Functional interface for text |
| [`UppercaseFormatter.java`](notifications/UppercaseFormatter.java) | Uses an anonymous class to format text |

## car-details

Constructor and toString.

| File | What it does |
|---|---|
| [`Car.java`](car-details/Car.java) | Car with color, year, make and model |
| [`CarDemo.java`](car-details/CarDemo.java) | Prints two cars |
| [`SuperCar.java`](car-details/SuperCar.java) | Supercar details |
| [`SuperCarDemo.java`](car-details/SuperCarDemo.java) | Prints two supercars |

## animal-inheritance

Animals that move in different ways.

| File | What it does |
|---|---|
| [`Animal.java`](animal-inheritance/Animal.java) | Base animal |
| [`Cat.java`](animal-inheritance/Cat.java) | Cat that jumps |
| [`Dog.java`](animal-inheritance/Dog.java) | Dog that barks |
| [`Fish.java`](animal-inheritance/Fish.java) | Fish that swims |

## student-progress

Study progress and GPA.

| File | What it does |
|---|---|
| [`StudentProgress.java`](student-progress/StudentProgress.java) | Stores major, progress and GPA |
| [`StudentProgressDemo.java`](student-progress/StudentProgressDemo.java) | Prints two students |

## car-engine

Car that starts, stops, drives and brakes.

| File | What it does |
|---|---|
| [`Car.java`](car-engine/Car.java) | Car with start, stop, drive and brake methods |
| [`CarEngineDemo.java`](car-engine/CarEngineDemo.java) | Drives two cars and shows if the engine is running |

## student-enrollment

Student objects with GPA and enrollment.

| File | What it does |
|---|---|
| [`Student.java`](student-enrollment/Student.java) | Student with age, GPA and enrollment status |
| [`StudentEnrollmentDemo.java`](student-enrollment/StudentEnrollmentDemo.java) | Creates two students and prints their details |

## How to run

Open a folder in the terminal, then:

```
javac *.java
java ClassName
```
