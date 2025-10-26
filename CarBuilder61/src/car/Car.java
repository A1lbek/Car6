package car;

import strategy.DrivingStrategy;

public abstract class Car {
    private DrivingStrategy drivingStrategy;

    public Car(DrivingStrategy drivingStrategy) {
        this.drivingStrategy = drivingStrategy;
    }

    public void performDrive() {
        drivingStrategy.drive();
    }

    public void setDrivingStrategy(DrivingStrategy drivingStrategy) {
        this.drivingStrategy = drivingStrategy;
    }

    public abstract void displayInfo();
}
