package services;

import models.Book;
import models.Catalog;

import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private Catalog catalog;

    public InventoryManager(Catalog catalog) {
        this.catalog = catalog;
    }

    public List<Book> booksNeedingRestock() {
        List<Book> result = new ArrayList<>();
        for (Book b : catalog.getAllBooks()) {
            if (b.getCopies() < 3) {
                result.add(b);
            }
        }
        return result;
    }

    public void forecastDemand() {
        System.out.println("Forecasting demand... (mock data)");
        for (Book b : catalog.getAllBooks()) {
            System.out.println("Expected demand for " + b.getTitle() + ": High");
        }
    }
}