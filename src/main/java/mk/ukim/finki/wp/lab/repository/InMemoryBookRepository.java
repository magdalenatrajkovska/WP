/*
package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Book;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class InMemoryBookRepository implements BookRepository {
    @Override
    public List<Book> findAll() {
        return DataHolder.books;
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {

        return DataHolder.books.stream()
                .filter(book -> {
                    boolean matchesText = true;
                    boolean matchesRating = true;

                    if (text != null && !text.isEmpty()) {
                        matchesText = book.getTitle()
                                .toLowerCase()
                                .contains(text.toLowerCase());
                    }

                    if (rating != null) {
                        matchesRating = book.getAverageRating() >= rating;
                    }

                    return matchesText && matchesRating;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Book findById(Long id) {
        return DataHolder.books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Book save(Book book) {
        DataHolder.books.add(book);
        return book;
    }

    @Override
    public Book update(Long id, Book book) {
        Book existing = findById(id);
        if (existing == null) return null;

        existing.setTitle(book.getTitle());
        existing.setGenre(book.getGenre());
        existing.setAverageRating(book.getAverageRating());
        existing.setAuthor(book.getAuthor());
        return existing;
    }

    @Override
    public void deleteById(Long id) {
        DataHolder.books.removeIf(b -> b.getId().equals(id));
    }


}
*/
