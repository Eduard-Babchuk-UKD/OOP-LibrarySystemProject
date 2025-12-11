package models;

import java.time.LocalDate;

public class Transaction {
    private String id;
    private User user;
    private Book book;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private TransactionStatus status;

    public Transaction(String id, User user, Book book, LocalDate issueDate) {
        this.id = id;
        this.user = user;
        this.book = book;
        this.issueDate = issueDate;
        this.status = TransactionStatus.ISSUED;
    }

    public void updateStatus(TransactionStatus newStatus) {
        this.status = newStatus;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isOverdue() {
        return returnDate != null && returnDate.isBefore(LocalDate.now());
    }

    public String getInfo() {
        return "Transaction: " + book.getInfo() + " | " + user.getName() + " | Status: " + status;
    }

    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public String getId() {
        return id;
    }
}