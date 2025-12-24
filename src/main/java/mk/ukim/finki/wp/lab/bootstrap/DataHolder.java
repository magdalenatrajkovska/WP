package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {

    public static List<Author> authors = new ArrayList<>();
    public static List<Book> books = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();

    private static long bookIdCounter = 1L;
    private static long authorIdCounter = 1L;

    public static Long nextBookId() { return bookIdCounter++; }
    public static Long nextAuthorId() { return authorIdCounter++; }

    @PostConstruct
    public void init() {
        // AUTHORS
        authors.add(new Author(nextAuthorId(), "George", "Martin", "USA", "Fantasy author"));
        authors.add(new Author(nextAuthorId(), "Isabel", "Allende", "Chile", "Fiction author"));
        authors.add(new Author(nextAuthorId(), "Haruki", "Murakami", "Japan", "Modern literature"));

        // BOOKS (поврзи со автор)
        books.add(new Book(nextBookId(), "Book1", "Fantasy", 4.5, authors.get(0)));
        books.add(new Book(nextBookId(), "Book2", "Drama", 3.8, authors.get(1)));
        books.add(new Book(nextBookId(), "Book3", "aaa", 4.8, authors.get(2)));

    }
}
