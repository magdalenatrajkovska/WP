package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Book;

import java.util.List;


    public interface BookService {
        List<Book> listAll();
        Book findById(Long id);
        Book save(String title, String genre, Double averageRating, Long authorId);
        Book edit(Long id, String title, String genre, Double averageRating, Long authorId);
        void deleteById(Long id);
        List<Book> findAllByAuthor(Long authorId);
    }
