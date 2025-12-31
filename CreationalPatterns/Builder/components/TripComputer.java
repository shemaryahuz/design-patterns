package CreationalPatterns.Builder.components;

import CreationalPatterns.Builder.products.Car;

public class TripComputer {
    private Car car;

    public void setCar(Car car) {
        this.car = car;
    }

    public String showFuelLevel() {
        return "Fuel level: " + car.getFuel() + " liters";
    }
}
