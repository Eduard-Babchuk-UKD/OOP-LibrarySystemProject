package patterns.factories;

import models.User;

public class ReaderFactory implements UserFactory {
    @Override
    public User createUser(String id, String name, String address, String contact) {
        return new User(id, name, address, contact);
    }
}