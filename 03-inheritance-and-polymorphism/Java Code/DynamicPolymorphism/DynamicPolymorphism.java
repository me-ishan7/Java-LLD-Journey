abstract class Car {
    protected String brand, model;
    protected boolean isEngineOn;
    protected int currentSpeed;
    public Car(String brand, String model) { this.brand = brand; this.model = model; }
    public void startEngine() { isEngineOn = true; System.out.println(brand + " " + model + " engine started."); }
    public void stopEngine() { isEngineOn = false; currentSpeed = 0; System.out.println("Engine stopped."); }
    public abstract void accelerate();
    public abstract void brake();
}
class ManualCar extends Car {
    private int currentGear;
    public ManualCar(String brand, String model) { super(brand, model); }
    public void shiftGear(int gear) { currentGear = gear; System.out.println("Gear: " + currentGear); }
    @Override public void accelerate() { currentSpeed += 20; System.out.println("Manual speed: " + currentSpeed); }
    @Override public void brake() { currentSpeed = Math.max(0, currentSpeed - 20); System.out.println("Manual speed: " + currentSpeed); }
}
class ElectricCar extends Car {
    private int batteryLevel = 100;
    public ElectricCar(String brand, String model) { super(brand, model); }
    public void chargeBattery() { batteryLevel = 100; System.out.println("Battery charged."); }
    @Override public void accelerate() { currentSpeed += 15; batteryLevel = Math.max(0, batteryLevel - 10); System.out.println("Electric speed: " + currentSpeed + ", battery: " + batteryLevel + "%"); }
    @Override public void brake() { currentSpeed = Math.max(0, currentSpeed - 15); System.out.println("Electric speed: " + currentSpeed + ". Regenerative braking."); }
}
public class DynamicPolymorphism {
    public static void main(String[] args) {
        Car car = new ManualCar("Toyota", "Supra");
        car.startEngine(); car.accelerate(); car.brake();
        car = new ElectricCar("Tesla", "Model 3");
        car.startEngine(); car.accelerate(); car.brake(); car.stopEngine();
    }
}
