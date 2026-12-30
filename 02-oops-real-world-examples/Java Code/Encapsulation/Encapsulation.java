/*
 * Encapsulation combines an object's data and the methods that operate
 * on that data in one class. Access modifiers control access to its state.
 */
class SportsCar {
    private final String brand;
    private final String model;
    private boolean isEngineOn = false;
    private int currentSpeed = 0;
    private int currentGear = 0;
    private String tyreCompany;

    public SportsCar(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public int getSpeed() {
        return currentSpeed;
    }

    public String getTyreCompany() {
        return tyreCompany;
    }

    public void setTyreCompany(String tyreCompany) {
        if (tyreCompany == null || tyreCompany.isBlank()) {
            System.out.println("Tyre company cannot be empty.");
            return;
        }
        this.tyreCompany = tyreCompany;
    }

    public void startEngine() {
        isEngineOn = true;
        System.out.println(brand + " " + model + " : Engine starts with a roar!");
    }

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

    public void accelerate() {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Engine is off! Cannot accelerate.");
            return;
        }
        currentSpeed += 20;
        System.out.println(brand + " " + model + " : Accelerating to " + currentSpeed + " km/h");
    }

    public void brake() {
        currentSpeed -= 20;
        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
        System.out.println(brand + " " + model + " : Braking! Speed is now " + currentSpeed + " km/h");
    }

    public void stopEngine() {
        isEngineOn = false;
        currentGear = 0;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off.");
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        SportsCar mySportsCar = new SportsCar("Ford", "Mustang");

        mySportsCar.startEngine();
        mySportsCar.shiftGear(1);
        mySportsCar.accelerate();
        mySportsCar.shiftGear(2);
        mySportsCar.accelerate();
        mySportsCar.brake();
        mySportsCar.stopEngine();

        // Direct access is not allowed because currentSpeed is private.
        // mySportsCar.currentSpeed = 500;

        System.out.println("Current Speed of My Sports Car is "
                + mySportsCar.getSpeed());

        mySportsCar.setTyreCompany("Michelin");
        System.out.println("Tyre company: " + mySportsCar.getTyreCompany());
    }
}
