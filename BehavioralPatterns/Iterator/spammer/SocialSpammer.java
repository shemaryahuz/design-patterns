package BehavioralPatterns.Iterator.spammer;

import BehavioralPatterns.Iterator.iterators.ProfileIterator;
import BehavioralPatterns.Iterator.profile.Profile;
import BehavioralPatterns.Iterator.socialNetworks.SocialNetwork;

public class SocialSpammer {
    private SocialNetwork network;
    private ProfileIterator iterator;

    public SocialSpammer(SocialNetwork network) {
        this.network = network;
    }

    public void setNetwork(SocialNetwork network) {
        this.network = network;
    }

    public void sendSpamToFriends(String profileEmail, String message) {
        System.out.println("\n== Iterating over friends ==");
        iterator = network.createFriendsIterator(profileEmail);
        while (iterator.hasNext()) {
            Profile profile = iterator.getNext();
            sendMessage(profile.getEmail(), message);
        }
    }

    public void sendSpamToCoworkers(String profileEmail, String message) {
        System.out.println("\n== Iterating over coworkers ==");
        iterator = network.createCoworkersIterator(profileEmail);
        while (iterator.hasNext()) {
            Profile profile = iterator.getNext();
            sendMessage(profile.getEmail(), message);
        }
    }

    public void sendMessage(String email, String message) {
        System.out.println("Sent message to '" + email + "': " + message);
    }
}
