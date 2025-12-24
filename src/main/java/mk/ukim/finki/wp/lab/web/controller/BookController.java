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

    //lista i filter
    @GetMapping
    public String getBooksPage(
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String filterName,
            @RequestParam(required = false) Double filterRating,
            Model model
    ) {
        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }

        // 🔹 ФИЛТЕР ЛОГИКА (како претходно)
        if (filterName != null && !filterName.isEmpty() && filterRating != null) {
            model.addAttribute("books",
                    bookService.searchBooks(filterName, filterRating));
        } else {
            model.addAttribute("books",
                    bookService.listAll());
        }

        return "listBooks";
    }

   //filetrot??????? sea saka
    @PostMapping
    public String filterBooks(
            @RequestParam(required = false) String filterName,
            @RequestParam(required = false) String filterRating
    ) {
        return "redirect:/books?filterName=" +
                (filterName == null ? "" : filterName) +
                "&filterRating=" +
                (filterRating == null ? "" : filterRating);
    }

   //dodavame -forma
    @GetMapping("/book-form")
    public String getAddBookPage(Model model) {
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("book", null); // важно за Thymeleaf
        return "book-form";
    }

   //edit
    @GetMapping("/book-form/{id}")
    public String getEditBookForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        if (book == null) {
            return "redirect:/books?error=BookNotFound";
        }

        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        return "book-form";
    }

    // add
    @PostMapping("/add")
    public String saveBook(
            @RequestParam String title,
            @RequestParam String genre,
            @RequestParam Double averageRating,
            @RequestParam Long authorId
    ) {
        bookService.save(title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    //edit again
    @PostMapping("/edit/{bookId}")
    public String editBook(
            @PathVariable Long bookId,
            @RequestParam String title,
            @RequestParam String genre,
            @RequestParam Double averageRating,
            @RequestParam Long authorId
    ) {
        Book edited = bookService.edit(bookId, title, genre, averageRating, authorId);
        if (edited == null) {
            return "redirect:/books?error=BookNotFound";
        }
        return "redirect:/books";
    }

   //del
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }

    // po avtor
    @GetMapping("/by-author/{authorId}")
    public String getBooksByAuthor(@PathVariable Long authorId, Model model) {
        model.addAttribute("books", bookService.findAllByAuthor(authorId));
        return "listBooks";
    }
}
