package CreationalPatterns.Builder.builders;

import CreationalPatterns.Builder.components.Engine;
import CreationalPatterns.Builder.components.TripComputer;
import CreationalPatterns.Builder.components.GPSNavigator;
import CreationalPatterns.Builder.products.Manual;

public class CarManualBuilder implements Builder {
    private Manual manual;

    public CarManualBuilder() {
        this.reset();
    }

    @Override
    public void reset() {
        this.manual = new Manual();
    }

    @Override
    public void setSeats(int seats) {
        this.manual.setSeatsInfo("Seats: " + seats);
    }

    @Override
    public void setEngine(Engine engine) {
        this.manual.setEngineInfo("Engine: volume - " + engine.getVolume() + ", type - " + engine.getType());
    }

    @Override
    public void setTripComputer(TripComputer tripComputer) {
        this.manual.setTripComputerInfo("Trip Computer: Functional");
    }

    @Override
    public void setGPSNavigator(GPSNavigator gpsNavigator) {
        this.manual.setGpsNavigatorInfo("GPS Navigator: " + gpsNavigator.getRoute());
    }

    public Manual getProduct() {
        Manual product = this.manual;
        this.reset();
        return product;
    }

}
