package models.booktypes;

import models.Book;

public class PrintedBook extends Book {
    public PrintedBook(String id, String title, String author, String isbn, String genre, int year, int copies) {
        super(id, title, author, isbn, genre, year, copies);
    }
}