abstract class Car {
    protected String brand, model;
    protected int currentSpeed;
    public Car(String brand, String model) { this.brand = brand; this.model = model; }
    public abstract void accelerate();
    public abstract void accelerate(int speed);
    public abstract void brake();
}
class ManualCar extends Car {
    private int currentGear;
    public ManualCar(String brand, String model) { super(brand, model); }
    public void shiftGear(int gear) { currentGear = gear; System.out.println("Gear: " + currentGear); }
    @Override public void accelerate() { currentSpeed += 10; System.out.println("Manual speed: " + currentSpeed); }
    @Override public void accelerate(int speed) { currentSpeed += speed; System.out.println("Manual speed: " + currentSpeed); }
    @Override public void brake() { currentSpeed = Math.max(0, currentSpeed - 10); System.out.println("Manual speed: " + currentSpeed); }
}
class ElectricCar extends Car {
    private int batteryLevel = 100;
    public ElectricCar(String brand, String model) { super(brand, model); }
    @Override public void accelerate() { currentSpeed += 15; batteryLevel = Math.max(0, batteryLevel - 10); System.out.println("Electric speed: " + currentSpeed + ", battery: " + batteryLevel + "%"); }
    @Override public void accelerate(int speed) { currentSpeed += speed; batteryLevel = Math.max(0, batteryLevel - 10); System.out.println("Electric speed: " + currentSpeed + ", battery: " + batteryLevel + "%"); }
    @Override public void brake() { currentSpeed = Math.max(0, currentSpeed - 15); System.out.println("Electric speed: " + currentSpeed + ". Regenerative braking."); }
}
public class StaticAndDynamicPolymorphism {
    public static void main(String[] args) {
        Car car = new ManualCar("Toyota", "Supra");
        car.accelerate(); car.accelerate(30); car.brake();
        car = new ElectricCar("Tesla", "Model 3");
        car.accelerate(); car.accelerate(25); car.brake();
    }
}
