package patterns.factories;

import models.Librarian;
import models.User;

public class LibrarianFactory implements UserFactory {
    @Override
    public User createUser(String id, String name, String address, String contact) {
        return new Librarian(id, name, address, contact, "Default", 1);
    }
}