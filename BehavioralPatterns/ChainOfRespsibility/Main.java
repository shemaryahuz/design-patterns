package BehavioralPatterns.ChainOfRespsibility;

import BehavioralPatterns.ChainOfRespsibility.middleware.Middleware;
import BehavioralPatterns.ChainOfRespsibility.middleware.RoleCheckMiddleware;
import BehavioralPatterns.ChainOfRespsibility.middleware.ThrottlingMiddleware;
import BehavioralPatterns.ChainOfRespsibility.middleware.UserExistsMiddleware;
import BehavioralPatterns.ChainOfRespsibility.server.Server;

public class Main {
    private static Server server;

    public static void main(String[] args) throws Exception {
        init();

        testLogin("admin@example.com", "admin_pass");
        testLogin("user@example.com", "user_pass");

        testLogin("user@example.com", "wrong_pass");
        testLogin("nonexistent@example.com", "wrong_pass");

        testLogin("user@example.com", "user_pass");
    }

    private static void init() {
        server = new Server();
        server.register("admin@example.com", "admin_pass");
        server.register("user@example.com", "user_pass");

        Middleware middleware = new ThrottlingMiddleware(2);
        middleware.linkWith(new UserExistsMiddleware(server)).linkWith(new RoleCheckMiddleware());

        server.setMiddleware(middleware);

        System.out.println("Registered users:");
        System.out.println("1. admin@example.com / admin_pass");
        System.out.println("2. user@example.com / user_pass");
        System.out.println();
    }

    private static void testLogin(String email, String password) {
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);

        boolean success = server.logIn(email, password);
        if (success) {
            System.out.println("User " + email + " has logged in successfully.");
        } else {
            System.out.println("User " + email + " failed to log in.");
        }
    }
}
