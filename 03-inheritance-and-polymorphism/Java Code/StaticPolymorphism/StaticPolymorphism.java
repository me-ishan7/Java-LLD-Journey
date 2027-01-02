class ManualCar {
    private String brand, model;
    private int currentSpeed;
    public ManualCar(String brand, String model) { this.brand = brand; this.model = model; }
    public void startEngine() { System.out.println(brand + " " + model + " engine started."); }
    public void stopEngine() { currentSpeed = 0; System.out.println("Engine stopped."); }
    public void accelerate() { currentSpeed += 10; System.out.println("Speed: " + currentSpeed); }
    public void accelerate(int speed) { currentSpeed += speed; System.out.println("Speed: " + currentSpeed); }
    public void brake() { currentSpeed = Math.max(0, currentSpeed - 10); System.out.println("Speed: " + currentSpeed); }
}
public class StaticPolymorphism {
    public static void main(String[] args) {
        ManualCar car = new ManualCar("Toyota", "Supra");
        car.startEngine(); car.accelerate(); car.accelerate(30); car.brake(); car.stopEngine();
    }
}
