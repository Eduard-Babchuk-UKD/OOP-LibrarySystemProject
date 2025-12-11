package models;

public abstract class Book {
    protected String id;
    protected String title;
    protected String author;
    protected String isbn;
    protected String genre;
    protected int year;
    protected int copies;

    public Book(String id, String title, String author, String isbn, String genre, int year, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
        this.year = year;
        this.copies = copies;
    }

    public void updateCopies(int count) {
        this.copies = count;
    }

    public String getInfo() {
        return title + " by " + author + " (" + year + ")";
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public int getCopies() {
        return copies;
    }
}