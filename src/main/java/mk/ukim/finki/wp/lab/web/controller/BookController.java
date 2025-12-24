package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.AuthorService;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    // Листање книги од БАЗА
    @GetMapping
    public String getBooksPage(@RequestParam(required = false) String error, Model model) {
        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }
        model.addAttribute("books", bookService.listAll()); // <-- од база
        return "listBooks";
    }

    // Отвори Add форма
    @GetMapping("/book-form")
    public String getAddBookPage(Model model) {
        model.addAttribute("authors", authorService.findAll()); // <-- од база
        return "book-form";
    }

    // Отвори Edit форма (важно: book од БАЗА)
    @GetMapping("/book-form/{id}")
    public String getEditBookForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id); // <-- од база
        if (book == null) {
            return "redirect:/books?error=BookNotFound";
        }

        model.addAttribute("book", book); // ќе ги пополни полињата во form
        model.addAttribute("authors", authorService.findAll()); // dropdown
        return "book-form";
    }

    // Add (persist во база)
    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        bookService.save(title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    // Edit (persist во база)
    @PostMapping("/edit/{bookId}")
    public String editBook(@PathVariable Long bookId,
                           @RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        Book edited = bookService.edit(bookId, title, genre, averageRating, authorId);
        if (edited == null) {
            return "redirect:/books?error=BookNotFound";
        }
        return "redirect:/books";
    }

    // Delete (persist во база)
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }

    //Прикажи книги според автор
    @GetMapping("/by-author/{authorId}")
    public String getBooksByAuthor(@PathVariable Long authorId, Model model) {
        model.addAttribute("books", bookService.findAllByAuthor(authorId));
        return "listBooks";
    }
}
