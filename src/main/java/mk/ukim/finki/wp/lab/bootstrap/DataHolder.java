package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.AuthorRepository;
import mk.ukim.finki.wp.lab.repository.BookRepository;
import org.springframework.stereotype.Component;

@Component
public class DataHolder {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataHolder(AuthorRepository authorRepository,
                      BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    public void init() {

        // за да не се дуплира при секој restart
        if (authorRepository.count() > 0) {
            return;
        }

        Author a1 = authorRepository.save(
                new Author("George", "Martin", "USA", "Fantasy author")
        );

        Author a2 = authorRepository.save(
                new Author("Haruki", "Murakami", "Japan", "Modern literature")
        );

        bookRepository.save(new Book("Book1", "Fantasy", 4.5, a1));
        bookRepository.save(new Book("Book2", "Novel", 4.8, a2));
    }
}
