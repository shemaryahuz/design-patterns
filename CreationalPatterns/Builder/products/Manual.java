package CreationalPatterns.Builder.products;

public class Manual {
    private String seatsInfo;
    private String engineInfo;
    private String tripComputerInfo;
    private String gpsNavigatorInfo;

    public void setSeatsInfo(String seatsInfo) {
        this.seatsInfo = seatsInfo;
    }

    public void setEngineInfo(String engineInfo) {
        this.engineInfo = engineInfo;
    }

    public void setTripComputerInfo(String tripComputerInfo) {
        this.tripComputerInfo = tripComputerInfo;
    }

    public void setGpsNavigatorInfo(String gpsNavigatorInfo) {
        this.gpsNavigatorInfo = gpsNavigatorInfo;
    }

    public String print() {
        String info = ""; 
        info += "Car Manual:\n";
        info += "Seats: " + seatsInfo + "\n";
        info += "Engine: " + engineInfo + "\n";
        info += "Trip Computer: " + tripComputerInfo + "\n";
        info += "GPS Navigator: " + gpsNavigatorInfo + "\n";
        return info;
    }
}