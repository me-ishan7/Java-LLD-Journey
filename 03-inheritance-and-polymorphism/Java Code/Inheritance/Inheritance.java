class Car {
    protected String brand, model;
    protected boolean isEngineOn;
    protected int currentSpeed;

    public Car(String brand, String model) {
        this.brand = brand; this.model = model;
    }
    public void startEngine() { isEngineOn = true; System.out.println(brand + " " + model + " engine started."); }
    public void stopEngine() { isEngineOn = false; currentSpeed = 0; System.out.println("Engine stopped."); }
    public void accelerate() { if (isEngineOn) currentSpeed += 10; System.out.println("Speed: " + currentSpeed); }
    public void brake() { currentSpeed = Math.max(0, currentSpeed - 10); System.out.println("Speed: " + currentSpeed); }
}
class ManualCar extends Car {
    private int currentGear;
    public ManualCar(String brand, String model) { super(brand, model); }
    public void shiftGear(int gear) { currentGear = gear; System.out.println("Gear: " + currentGear); }
}
class ElectricCar extends Car {
    private int batteryLevel = 100;
    public ElectricCar(String brand, String model) { super(brand, model); }
    public void chargeBattery() { batteryLevel = 100; System.out.println("Battery charged to 100%."); }
}
public class Inheritance {
    public static void main(String[] args) {
        ManualCar manual = new ManualCar("Toyota", "Supra");
        manual.startEngine(); manual.shiftGear(1); manual.accelerate(); manual.brake(); manual.stopEngine();
        ElectricCar electric = new ElectricCar("Tesla", "Model 3");
        electric.startEngine(); electric.accelerate(); electric.brake(); electric.chargeBattery(); electric.stopEngine();
    }
}
