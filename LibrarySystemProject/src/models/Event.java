package models;

import java.time.LocalDate;

public class Event {
    private String title;
    private LocalDate date;
    private String description;

    public Event(String title, LocalDate date, String description) {
        this.title = title;
        this.date = date;
        this.description = description;
    }

    public String getInfo() {
        return title + " on " + date + ": " + description;
    }
}