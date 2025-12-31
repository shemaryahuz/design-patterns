package BehavioralPatterns.Iterator.socialNetworks;

import java.util.ArrayList;
import java.util.List;

import BehavioralPatterns.Iterator.iterators.LinkedInIterator;
import BehavioralPatterns.Iterator.iterators.ProfileIterator;
import BehavioralPatterns.Iterator.profile.Profile;

public class LinkedIn implements SocialNetwork {
    private List<Profile> profiles;

    public LinkedIn(List<Profile> profiles) {
        this.profiles = profiles;
    }

    @Override
    public ProfileIterator createFriendsIterator(String profileEmail) {
        return new LinkedInIterator(this, "friends", profileEmail);
    }

    @Override
    public ProfileIterator createCoworkersIterator(String profileEmail) {
        return new LinkedInIterator(this, "coworkers", profileEmail);
    }

    public Profile requestContactFromLinkedIn(String profileEmail) {
        simulateNetworkLatency();
        System.out.println("LinkedIn: loading profile '" + profileEmail + "'...");

        return findProfile(profileEmail);
    }

    public List<String> requestRelatedContactsFromLinkedIn(String profileEmail, String contactType) {
        simulateNetworkLatency();
        System.out.println("LinkedIn: loading '" + contactType + "' list of '" + profileEmail + "'...");

        Profile profile = findProfile(profileEmail);
        if (profile != null) {
            return new ArrayList<>(profile.getContacts().values());
        }
        return new ArrayList<>();
    }

    private Profile findProfile(String profileEmail) {
        for (Profile profile : profiles) {
            if (profile.getEmail().equalsIgnoreCase(profileEmail)) {
                return profile;
            }
        }
        return null;
    }

    private void simulateNetworkLatency() {
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
