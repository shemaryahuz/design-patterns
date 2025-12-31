package BehavioralPatterns.ChainOfRespsibility.middleware;

public class ThrottlingMiddleware extends Middleware {
    private int requestPerMinute;
    private int requests;
    private long currentTime;

    public ThrottlingMiddleware(int requestPerMinute) {
        this.requestPerMinute = requestPerMinute;
        this.currentTime = System.currentTimeMillis();
    }

    @Override
    public boolean check(String email, String password) {
        if (System.currentTimeMillis() - currentTime > 60000) {
            requests = 0;
            currentTime = System.currentTimeMillis();
        }

        if (requests >= requestPerMinute) {
            System.out.println("Too many requests!");
            return false;
        }
        requests++;
        return checkNext(email, password);
    }
}
