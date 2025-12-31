package CreationalPatterns.Builder;

import CreationalPatterns.Builder.builders.CarBuilder;
import CreationalPatterns.Builder.builders.CarManualBuilder;
import CreationalPatterns.Builder.products.Car;
import CreationalPatterns.Builder.products.Manual;

public class Main {
    public static void main(String[] args) {

        // create director and builders
        Director director = new Director();
        CarBuilder carBuilder = new CarBuilder();
        CarManualBuilder manualBuilder = new CarManualBuilder();

        // sports Car
        director.constructSportsCar(carBuilder);
        printCar("Sports Car", carBuilder.getProduct());

        director.constructSportsCar(manualBuilder);
        printManual("Sports Car", manualBuilder.getProduct());

        // suv
        director.constructSUV(carBuilder);
        printCar("SUV", carBuilder.getProduct());

        director.constructSUV(manualBuilder);
        printManual("SUV", manualBuilder.getProduct());
    }

    private static void printCar(String type, Car car) {
        System.out.println(type + " built:\n" +
                "Seats: " + car.getSeats() +
                ", Engine: " + car.getEngine().getType());
    }

    private static void printManual(String type, Manual manual) {
        System.out.println(type + " Manual built:\n" + manual.print());
    }
}