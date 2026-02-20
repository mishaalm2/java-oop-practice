public class SuperCar {

    String SuperCar;
    int Speed;
    double gasTankSize;
    boolean isRegistered;

    SuperCar(String SuperCar, int Speed, double gasTankSize) {
        this.SuperCar = SuperCar;
        this.Speed = Speed;
        this.gasTankSize = gasTankSize;
        this.isRegistered = true;

    }

    @Override
    public String toString(){

        return "\nCar Model: "+ this.SuperCar + "\nCar Speed: " + this.Speed + "\nCar GasTankSize: " + this.gasTankSize
                + " \nis the car registered? ( true / false ): " + this.isRegistered;

    }
}
