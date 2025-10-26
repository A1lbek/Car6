package car;

import strategy.DrivingStrategy;

public class Sedan extends Car {
    public Sedan(DrivingStrategy drivingStrategy) {
        super(drivingStrategy);
    }

    @Override
    public void displayInfo() {
        System.out.println("This is a Sedan.");
    }
}
