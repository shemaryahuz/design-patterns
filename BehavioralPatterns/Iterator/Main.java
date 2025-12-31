package BehavioralPatterns.Iterator;

import java.util.ArrayList;
import java.util.List;

import BehavioralPatterns.Iterator.profile.Profile;
import BehavioralPatterns.Iterator.socialNetworks.Facebook;
import BehavioralPatterns.Iterator.socialNetworks.LinkedIn;
import BehavioralPatterns.Iterator.socialNetworks.SocialNetwork;
import BehavioralPatterns.Iterator.spammer.SocialSpammer;

public class Main {
    public static void main(String[] args) {
        List<Profile> profiles = createProfiles();

        SocialNetwork facebook = new Facebook(profiles);
        SocialNetwork linkedIn = new LinkedIn(profiles);

        test(facebook);
        test(linkedIn);
    }

    private static List<Profile> createProfiles() {
        List<Profile> profiles = new ArrayList<>();

        profiles.add(new Profile("anna@example.com", "anna@example.com", "Friend 1", "friend1@example.com", "Friend 2",
                "friend2@example.com"));

        profiles.add(new Profile("friend1@example.com", "friend1@example.com"));
        profiles.add(new Profile("friend2@example.com", "friend2@example.com"));

        return profiles;
    }

    private static void test(SocialNetwork network) {
        SocialSpammer spammer = new SocialSpammer(network);
        spammer.sendSpamToFriends("anna@example.com", "Hey! Check out this cool stuff!");
        spammer.sendSpamToCoworkers("anna@example.com", "Let's connect professionally!");
    }
}
