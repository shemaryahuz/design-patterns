package BehavioralPatterns.Iterator.profile;

import java.util.HashMap;
import java.util.Map;

public class Profile {
    private String name;
    private String email;
    private Map<String, String> contacts = new HashMap<>();

    public Profile(String name, String email, String... contacts) {
        this.name = name;
        this.email = email;

        // contacts array contains pairs of contact name and contact email
        for (int i = 0; i < contacts.length; i += 2) {
            if (i + 1 < contacts.length) {
                this.contacts.put(contacts[i], contacts[i + 1]);
            }
        }
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Map<String, String> getContacts() {
        return contacts;
    }
}
