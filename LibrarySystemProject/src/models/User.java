package models;

import patterns.observers.Observer;

import java.util.ArrayList;
import java.util.List;

public class User implements Observer {
    protected String id;
    protected String name;
    protected String address;
    protected String contactInfo;
    protected List<Book> borrowedBooks = new ArrayList<>();

    public User(String id, String name, String address, String contactInfo) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contactInfo = contactInfo;
    }

    public void addBook(Book book) {
        borrowedBooks.add(book);
    }

    public void removeBook(Book book) {
        borrowedBooks.remove(book);
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public String getHistory() {
        return "User " + name + " has borrowed " + borrowedBooks.size() + " books.";
    }

    public String getName() {
        return name;
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + name + ": " + message);
    }
}