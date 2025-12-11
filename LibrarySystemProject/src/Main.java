import models.*;
import services.EventManager;
import models.booktypes.EBook;
import services.InventoryManager;
import models.booktypes.PrintedBook;
import services.NotificationService;
import patterns.factories.UserFactory;
import patterns.factories.ReaderFactory;
import patterns.strategies.SearchByTitle;
import patterns.command.IssueBookCommand;
import patterns.strategies.SearchByAuthor;
import patterns.strategies.SearchStrategy;
import patterns.factories.LibrarianFactory;

import java.util.List;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== STARTING LIBRARY SYSTEM DEMO ===");

        System.out.println("\n--- СТВОРЕННЯ КНИГ ---");
        PrintedBook book1 = new PrintedBook("1", "1984", "George Orwell", "111", "Dystopia", 1949, 5);
        EBook book2 = new EBook("2", "Digital Fortress", "Dan Brown", "222", "Thriller", 1998, 10, "http://ebooks.com/df");
        System.out.printf("Created PrintedBook: %s\n", book1.getInfo());
        System.out.printf("Created EBook: %s\n", book2.getInfo());

        System.out.println("\n--- ІНІЦІАЛІЗАЦІЯ СИСТЕМИ ---");
        Catalog catalog = new Catalog();
        Librarian librarian = new Librarian("l1", "Anna", "Library St", "anna@lib.com", "Chief", 10);
        User reader = new User("u1", "John", "Reader Ave", "john@mail.com");
        System.out.printf("Librarian created: %s\nUser created: %s\n", librarian.getName(), reader.getName());

        System.out.println("\n--- ДОДАВАННЯ КНИГ ДО КАТАЛОГУ ---");
        librarian.addBookToCatalog(catalog, book1);
        librarian.addBookToCatalog(catalog, book2);
        System.out.printf("Catalog now has %d books.\n", catalog.getAllBooks().size());

        System.out.println("\n--- ВИДАЧА КНИГ КОРИСТУВАЧУ ---");
        librarian.issueBook(reader, book1);
        Transaction t1 = new Transaction("tx1", reader, book1, LocalDate.now());
        System.out.println("Transaction created:");
        System.out.println(t1.getInfo());

        System.out.println("\n--- ПОВЕРНЕННЯ КНИГИ КОРИСТУВАЧЕМ ---");
        t1.setReturnDate(LocalDate.now().plusDays(14));
        t1.updateStatus(TransactionStatus.RETURNED);
        librarian.returnBook(reader, book1);
        System.out.println("Transaction updated:");
        System.out.println(t1.getInfo());
        System.out.printf("Is book overdue? %b\n", t1.isOverdue());

        System.out.println("\n--- СПОВІЩЕННЯ ---");
        NotificationService notifyService = new NotificationService();
        notifyService.subscribe(reader);
        notifyService.notifyAll("Please return your books before 25.06!");

        System.out.println("\n--- ПОШУК КНИГИ ЗА АВТОРОМ 'Orwell' ---");
        SearchStrategy byAuthor = new SearchByAuthor();
        for (Book b : byAuthor.search(catalog.getAllBooks(), "Orwell")) {
            System.out.println("- " + b.getInfo());
        }

        System.out.println("\n--- РЕЄСТРАЦІЯ КОРИСТУВАЧІВ ---");
        LibrarySystem system = new LibrarySystem();
        system.registerUser(reader);
        system.addBook(book1);
        system.addBook(book2);
        System.out.println("Зареєстровані користувачі:");
        for (User u : system.getUsers()) {
            System.out.println("- " + u.getName());
        }

        System.out.println("\n--- ВИДАЧА ТА ПОВЕРНЕННЯ КНИГ ---");
        system.issueBook("tx2", reader, book2);
        system.returnBook("tx2");

        System.out.println("\n--- СТВОРЕННЯ КОРИСТУВАЧІВ ЧЕРЕЗ ШАБЛОНИ ---");
        UserFactory readerFactory = new ReaderFactory();
        UserFactory librarianFactory = new LibrarianFactory();
        User reader2 = readerFactory.createUser("u2", "Maria", "Maple St", "maria@mail.com");
        User lib2 = librarianFactory.createUser("lib2", "Derek", "Office 9", "derek@lib.com");
        System.out.printf("Created reader: %s\nCreated librarian: %s\n", reader2.getName(), lib2.getName());

        System.out.println("\n--- ВИДАЧА КНИГИ З МОЖЛИВІСТЮ ПОВЕРНЕННЯ ---");
        IssueBookCommand cmd = new IssueBookCommand(system, reader, book1, "tx100");
        cmd.execute();
        System.out.println("Book issued.");
        cmd.undo();
        System.out.println("Book return undone.");

        System.out.println("\n--- ГЕНЕРАЦІЯ ЗВІТУ ---");
        List<String> reportData = List.of("1984 - 10 times borrowed", "Digital Fortress - 5 times");
        Report report = new Report("Most Popular Books", "June 2025", reportData);
        report.generateReport();
        report.exportAsTxt();

        System.out.println("\n--- ІНВЕНТЕРЕЗАЦІЯ ---");
        InventoryManager im = new InventoryManager(catalog);
        System.out.println("Books needing restock:");
        for (Book b : im.booksNeedingRestock()) {
            System.out.println("- " + b.getInfo());
        }
        im.forecastDemand();

        System.out.println("\n--- УПРАВЛІННЯ ПОДІЯМИ БІБЛІОТЕКИ ---");
        EventManager em = new EventManager(system.getNotificationService());
        em.createEvent("Book Club", "Discussing Orwell's 1984", LocalDate.of(2025, 6, 25));
        System.out.println("Upcoming Events:");
        em.listEvents();

        System.out.println("\n=== LIBRARY SYSTEM DEMO COMPLETE ===");
    }
}