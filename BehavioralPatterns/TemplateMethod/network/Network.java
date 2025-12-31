package BehavioralPatterns.TemplateMethod.network;

public abstract class Network {
    protected String username;
    protected String password;

    public boolean post(String message) {
        boolean result = false;
        if (logIn(message, message)) {
            result = sendData(message.getBytes());
            logOut();
        }
        return result;
    }

    abstract boolean logIn(String username, String password);

    abstract boolean sendData(byte[] data);

    abstract void logOut();
}
