package CreationalPatterns.Singleton;

public class DataService {
    private static DataService instance;

    private String data;

    private DataService(String data) {
        this.data = data;
    }

    public static DataService getInstance(String data) {
        if (instance == null) {
            instance = new DataService(data);
        }
        return instance;
    }

    public String getData() {
        return data;
    }
}
