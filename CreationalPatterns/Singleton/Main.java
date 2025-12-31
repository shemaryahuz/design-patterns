package CreationalPatterns.Singleton;

public class Main {
    public static void main(String[] args) {
        DataService service1 = DataService.getInstance("Initial Data");
        System.out.println("Service1 Data: " + service1.getData());

        DataService service2 = DataService.getInstance("New Data");
        System.out.println("Service2 Data: " + service2.getData());

        System.out.println("Are both instances the same? " + (service1 == service2));
    }
}
