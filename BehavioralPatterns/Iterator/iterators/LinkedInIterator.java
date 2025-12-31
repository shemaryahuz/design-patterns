package BehavioralPatterns.Iterator.iterators;

import java.util.ArrayList;
import java.util.List;

import BehavioralPatterns.Iterator.profile.Profile;
import BehavioralPatterns.Iterator.socialNetworks.LinkedIn;

public class LinkedInIterator implements ProfileIterator {
    private LinkedIn linkedIn;
    private String type;
    private String email;
    private int position = 0;
    private List<String> emails = new ArrayList<>();
    private List<Profile> cache = new ArrayList<>();

    public LinkedInIterator(LinkedIn linkedIn, String type, String email) {
        this.linkedIn = linkedIn;
        this.type = type;
        this.email = email;
    }

    @Override
    public boolean hasNext() {
        lazyLoad();
        return position < emails.size();
    }

    @Override
    public Profile getNext() {
        if (!hasNext()) {
            return null;
        }
        String friensEmail = emails.get(position);
        Profile friensProfile = cache.get(position);

        if (friensProfile == null) {
            friensProfile = linkedIn.requestContactFromLinkedIn(friensEmail);
            cache.set(position, friensProfile);
        }
        position++;

        return friensProfile;
    }

    @Override
    public void reset() {
        position = 0;
    }

    private void lazyLoad() {
        if (emails.isEmpty()) {
            List<String> profiles = linkedIn.requestRelatedContactsFromLinkedIn(email, type);
            for (String profile : profiles) {
                emails.add(profile);
                cache.add(null);
            }
        }
    }
}
