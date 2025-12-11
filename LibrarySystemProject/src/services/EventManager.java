package services;

import models.Event;

import java.util.ArrayList;
import java.util.List;

public class EventManager {
    private List<Event> events = new ArrayList<>();
    private NotificationService notificationService;

    public EventManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void createEvent(String title, String desc, java.time.LocalDate date) {
        Event event = new Event(title, date, desc);
        events.add(event);
        notificationService.notifyAll("New Event: " + event.getInfo());
    }

    public void listEvents() {
        System.out.println("Upcoming Events:");
        for (Event e : events) {
            System.out.println("- " + e.getInfo());
        }
    }
}