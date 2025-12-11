package patterns.factories;

import models.User;

public interface UserFactory {
    User createUser(String id, String name, String address, String contact);
}