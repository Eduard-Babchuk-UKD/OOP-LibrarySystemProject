package models.booktypes;

import models.Book;

public class EBook extends Book {
    private String downloadLink;

    public EBook(String id, String title, String author, String isbn, String genre, int year, int copies, String downloadLink) {
        super(id, title, author, isbn, genre, year, copies);
        this.downloadLink = downloadLink;
    }

    public String getDownloadLink() {
        return downloadLink;
    }
}