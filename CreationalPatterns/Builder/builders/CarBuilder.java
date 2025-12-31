package CreationalPatterns.Builder.builders;

import CreationalPatterns.Builder.components.Engine;
import CreationalPatterns.Builder.components.GPSNavigator;
import CreationalPatterns.Builder.components.TripComputer;
import CreationalPatterns.Builder.products.Car;

public class CarBuilder implements Builder {
    private Car car;

    public CarBuilder() {
        this.reset();
    }

    @Override
    public void reset() {
        this.car = new Car();
    }

    @Override
    public void setSeats(int number) {
        this.car.setSeats(number);
    }

    @Override
    public void setEngine(Engine engine) {
        this.car.setEngine(engine);
    }

    @Override
    public void setTripComputer(TripComputer tripComputer) {
        this.car.setTripComputer(tripComputer);
    }

    @Override
    public void setGPSNavigator(GPSNavigator gpsNavigator) {
        this.car.setGpsNavigator(gpsNavigator);
    }

    public Car getProduct() {
        Car product = this.car;
        this.reset();
        return product;
    }
}