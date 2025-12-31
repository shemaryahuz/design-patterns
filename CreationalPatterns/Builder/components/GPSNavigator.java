package CreationalPatterns.Builder.components;

public class GPSNavigator {
    private String route;

    public GPSNavigator() {
        this.route = "221B, Baker Street, London to Scotland Yard, 8-10 Broadway, London";
    }

    public String getRoute() {
        return route;
    }
}
