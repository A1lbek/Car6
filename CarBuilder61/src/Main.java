import car.*;
import strategy.*;

public class Main {
    public static void main(String[] args) {
        // Create strategies
        DrivingStrategy eco = new EcoDriving();
        DrivingStrategy sport = new SportDriving();
        DrivingStrategy offroad = new OffRoadDriving();

        // Create car with initial strategy
        Car myCar = new Sedan(eco);
        myCar.displayInfo();
        myCar.performDrive();

        // Change strategy at runtime
        System.out.println("\nSwitching to Sport mode...");
        myCar.setDrivingStrategy(sport);
        myCar.performDrive();

        // Create another car
        Car jeep = new SUV(offroad);
        jeep.displayInfo();
        jeep.performDrive();
    }
}
