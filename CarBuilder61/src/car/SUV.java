package car;

import strategy.DrivingStrategy;

public class SUV extends Car {
    public SUV(DrivingStrategy drivingStrategy) {
        super(drivingStrategy);
    }

    @Override
    public void displayInfo() {
        System.out.println("This is an SUV.");
    }
}
