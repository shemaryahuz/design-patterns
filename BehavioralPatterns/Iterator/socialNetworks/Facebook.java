package BehavioralPatterns.Iterator.socialNetworks;

import java.util.ArrayList;
import java.util.List;

import BehavioralPatterns.Iterator.profile.Profile;
import BehavioralPatterns.Iterator.iterators.FacebookIterator;
import BehavioralPatterns.Iterator.iterators.ProfileIterator;

public class Facebook implements SocialNetwork {
    private List<Profile> profiles;

    public Facebook(List<Profile> profiles) {
        this.profiles = profiles;
    }

    @Override
    public ProfileIterator createFriendsIterator(String profileEmail) {
        return new FacebookIterator(this, "friends", profileEmail);
    }

    @Override
    public ProfileIterator createCoworkersIterator(String profileEmail) {
        return new FacebookIterator(this, "coworkers", profileEmail);
    }

    public Profile requestProfileFromFacebook(String profileEmail) {
        simulateNetworkLatency();
        System.out.println("Facebook: loading profile '" + profileEmail + "'...");

        return findProfile(profileEmail);
    }

    public List<String> requestProfileFriendsFromFacebook(String profileEmail, String contactType) {
        simulateNetworkLatency();
        System.out.println("Facebook: loading '" + contactType + "' list of '" + profileEmail + "'...");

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
