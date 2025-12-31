package CreationalPatterns.Builder;

import CreationalPatterns.Builder.builders.Builder;
import CreationalPatterns.Builder.components.Engine;
import CreationalPatterns.Builder.components.GPSNavigator;
import CreationalPatterns.Builder.components.TripComputer;

public class Director {
    
    public void constructSportsCar(Builder builder) {
        builder.reset();
        builder.setSeats(2);
        builder.setEngine(new Engine(3.0, "V8"));
        builder.setTripComputer(new TripComputer());
        builder.setGPSNavigator(new GPSNavigator());
    }

    public void constructSUV(Builder builder) {
        builder.reset();
        builder.setSeats(7);
        builder.setEngine(new Engine(2.5, "V6"));
        builder.setTripComputer(new TripComputer());
        builder.setGPSNavigator(new GPSNavigator());
    }
}
