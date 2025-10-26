package strategy;

public class OffRoadDriving implements DrivingStrategy {
    @Override
    public void drive() {
        System.out.println("Driving carefully on rough terrain.");
    }
}
