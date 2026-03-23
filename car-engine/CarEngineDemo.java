public class CarEngineDemo {
    public static void main(String[] args) {

        Car car = new Car("Ford", "Explorer", 2015, 157999.80);
        Car car2 = new Car("Dodge", "Durango", 2020, 189800.50);


        //car.isRunning = true;
        System.out.println("|--- FORD & DODGE MOTOR COMPANIES ---|\n");

        System.out.println("CAR #1: "+car.make + " " + car.model );
        System.out.println("CAR #2: "+car2.make + " " + car2.model +"\n");

        System.out.println("CAR BRAND: "+car.make);
        System.out.println("CAR MODEL: "+car.model);
        System.out.println("is the car running? ( true / false ): "+car.isRunning);
        System.out.println("CAR PRICE: "+car.price + "$\n");

        System.out.println("if you switch on the engine it'll be ( true ). ");
        System.out.println("if you switch off the engine it'll be ( false ). \n");
        System.out.println("is the engine running? ( true / false ): " + car.isRunning);
        car.start();
        System.out.println("is the engine running? ( true / false ): " +car.isRunning);
        car.stop();
        System.out.println("is the engine running? ( true / false ): " +car.isRunning + "\n");

        car.drive();
        car.brake();

        System.out.println("\n|--- DODGE DURANGO ---|");
        System.out.println("CAR BRAND: "+car2.make);
        System.out.println("CAR MODEL: "+car2.model);
        System.out.println("is the car running? ( true / false ): "+car2.isRunning);
        System.out.println("CAR PRICE: "+car2.price + "$\n");

        System.out.println("if you switch on the engine it'll be ( true ). ");
        System.out.println("if you switch off the engine it'll be ( false ). \n");
        System.out.println("is the engine running? ( true / false ): " + car2.isRunning);
        car2.start();
        System.out.println("is the engine running? ( true / false ): " +car2.isRunning);
        car2.stop();
        System.out.println("is the engine running? ( true / false ): " +car2.isRunning + "\n");

        car2.drive();
        car2.brake();

    }
}
