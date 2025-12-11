package models;

public class Librarian extends User {
    private String position;
    private int accessLevel;

    public Librarian(String id, String name, String address, String contactInfo, String position, int accessLevel) {
        super(id, name, address, contactInfo);
        this.position = position;
        this.accessLevel = accessLevel;
    }

    public void issueBook(User user, Book book) {
        user.addBook(book);
        System.out.println("Book issued: " + book.getInfo() + " to " + user.getName());
    }

    public void returnBook(User user, Book book) {
        user.removeBook(book);
        System.out.println("Book returned: " + book.getInfo() + " by " + user.getName());
    }

    public void addBookToCatalog(Catalog catalog, Book book) {
        catalog.addBook(book);
        System.out.println("Book added to catalog: " + book.getInfo());
    }
}