//import java.sql.SQLOutput;

public class Car {

    String make;
    String model;
    int year;
    double price;
    boolean isRunning = false;

     public Car(String make, String model, int year, double price){
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public void start(){
        isRunning = true;
        System.out.println("You start the engine");
    }
    public void stop(){
        isRunning = false;
        System.out.println("You stop the engine");
    }
    public void drive(){
        System.out.println("You drive the " + make + " " + model);
    }
    public void brake(){
        System.out.println("You brake the " + make + " " + model);

    }

}
