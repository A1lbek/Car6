package strategy;

public class EcoDriving implements DrivingStrategy {
    @Override
    public void drive() {
        System.out.println("Driving efficiently to save fuel.");
    }
}
