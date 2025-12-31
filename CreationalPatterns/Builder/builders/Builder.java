package CreationalPatterns.Builder.builders;

import CreationalPatterns.Builder.components.Engine;
import CreationalPatterns.Builder.components.GPSNavigator;
import CreationalPatterns.Builder.components.TripComputer;

public interface Builder {
    void reset();
    void setSeats(int number);
    void setEngine(Engine engine);
    void setTripComputer(TripComputer tripComputer);
    void setGPSNavigator(GPSNavigator gpsNavigator);
}
