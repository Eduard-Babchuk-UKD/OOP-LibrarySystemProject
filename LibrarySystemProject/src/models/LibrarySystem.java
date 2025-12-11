package models;

import services.NotificationService;
import patterns.strategies.SearchStrategy;

import java.util.ArrayList;
import java.util.List;

public class LibrarySystem {
    private Catalog catalog = new Catalog();
    private List<User> users = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();
    private NotificationService notifications = new NotificationService();

    public void registerUser(User user) {
        users.add(user);
        notifications.subscribe(user);
    }

    public void addBook(Book book) {
        catalog.addBook(book);
    }

    public void issueBook(String transactionId, User user, Book book) {
        Transaction transaction = new Transaction(transactionId, user, book, java.time.LocalDate.now());
        transactions.add(transaction);
        user.addBook(book);
    }

    public void returnBook(String transactionId) {
        for (Transaction t : transactions) {
            if (t.getStatus() == TransactionStatus.ISSUED && t.getId().equals(transactionId)) {
                t.setReturnDate(java.time.LocalDate.now());
                t.updateStatus(TransactionStatus.RETURNED);
                t.getUser().removeBook(t.getBook());
                notifications.notifyAll("Thanks for returning book: " + t.getBook().title);
            }
        }
    }

    public List<Book> searchBooks(SearchStrategy strategy, String keyword) {
        return strategy.search(catalog.getAllBooks(), keyword);
    }

    public NotificationService getNotificationService() {
        return notifications;
    }

    public List<User> getUsers() {
        return users;
    }
}