package patterns.command;

import models.Book;
import models.LibrarySystem;
import models.User;

public class IssueBookCommand implements Command {
    private User user;
    private Book book;
    private LibrarySystem system;
    private String transactionId;

    public IssueBookCommand(LibrarySystem system, User user, Book book, String transactionId) {
        this.system = system;
        this.user = user;
        this.book = book;
        this.transactionId = transactionId;
    }

    @Override
    public void execute() {
        system.issueBook(transactionId, user, book);
    }

    @Override
    public void undo() {
        system.returnBook(transactionId);
    }
}