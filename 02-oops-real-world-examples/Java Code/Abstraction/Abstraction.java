/*
 * Car Interface:
 * Acts as an interface for the outside world to operate the car.
 * It tells WHAT the car can do rather than HOW it does it.
 *
 * A Car interface cannot be instantiated directly. A concrete class
 * must implement it and provide the implementation of its methods.
 *
 * Real-world example:
 * You can operate a car using pedals, buttons and the steering wheel.
 * You do not need to know how the engine or transmission works internally.
 */
interface Car {
    void startEngine();
    void shiftGear(int gear);
    void accelerate();
    void brake();
    void stopEngine();
}

/*
 * SportsCar is a concrete class that implements the Car interface.
 * It provides the actual implementation of the operations declared by Car.
 */
class SportsCar implements Car {
    private final String brand;
    private final String model;
    private boolean isEngineOn = false;
    private int currentSpeed = 0;
    private int currentGear = 0;

    public SportsCar(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public void startEngine() {
        if (isEngineOn) {
            System.out.println(brand + " " + model + " : Engine is already on.");
            return;
        }
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine starts with a roar!");
    }

    @Override
    public void shiftGear(int gear) {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Engine is off! Cannot shift gear.");
            return;
        }
        if (gear < 0 || gear > 6) {
            System.out.println("Invalid gear: " + gear);
            return;
        }
        currentGear = gear;
        System.out.println(brand + " " + model + " : Shifted to gear " + currentGear);
    }

    @Override
    public void accelerate() {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + " km/h");
    }

    @Override
    public void brake() {
        currentSpeed -= 20;
        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
        System.out.println(brand + " " + model + " : Braking! Speed is now " + currentSpeed + " km/h");
    }

    @Override
    public void stopEngine() {
        isEngineOn = false;
        currentGear = 0;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off.");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        // Interface reference points to a concrete SportsCar object.
        Car myCar = new SportsCar("Ford", "Mustang");

        myCar.startEngine();
        myCar.shiftGear(1);
        myCar.accelerate();
        myCar.shiftGear(2);
        myCar.accelerate();
        myCar.brake();
        myCar.stopEngine();
    }
}
