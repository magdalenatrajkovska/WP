package mk.ukim.finki.wp.lab.bootstrap;

import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;

import java.util.ArrayList;
import java.util.List;

public class DataHolder {
    public static List<Book> books = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();

    public void init(){
        books.add(new Book("Good Omens", "Fantasy", 4.7));
        books.add(new Book("Zoki Poki", "Comedy", 4.7));
        books.add(new Book("Shadow and bone", "Fantasy", 5.7));
        books.add(new Book("Teh Phantom of Menace", "Sci-Fi", 6.7));
        books.add(new Book("1984", "Dystopian", 5.0));
        books.add(new Book("Harry Potter and the Sorceres Stone", "Fantasy", 6.0));
        books.add(new Book("Harry Potter and the chamber of secrets", "Fantasy", 9.7));
        books.add(new Book("Harry potter and the prisoner of Azkaban", "Fantasy", 8.7));
        books.add(new Book("Harry Potter and the goblet of Fire", "Fantasy", 7.7));
        books.add(new Book("Harry potter and the half blood prince", "Fantasy", 9.7));

    }
}
