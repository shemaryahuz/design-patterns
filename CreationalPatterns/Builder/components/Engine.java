package CreationalPatterns.Builder.components;

public class Engine {
    private final double volume;
    private final String type;

    public Engine(double volume, String type) {
        this.volume = volume;
        this.type = type;
    }

    public double getVolume() {
        return volume;
    }

    public String getType() {
        return type;
    }
}