package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.BookService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

@WebServlet(name="BookListServlet", urlPatterns = "")
public class BookListServlet extends HttpServlet {
    private final SpringTemplateEngine springTemplateEngine;
    private final BookService bookService;

    public BookListServlet(final SpringTemplateEngine springTemplateEngine, final BookService bookService) {
        this.springTemplateEngine = springTemplateEngine;
        this.bookService = bookService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException, IOException {
        IWebExchange webExchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);

        List<Book> books = null;


        String filterName = req.getParameter("filterName");
        double filterRating = -1;

        try{
            filterRating=Double.parseDouble(req.getParameter("filterRating"));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        if(filterName != null && !filterName.isEmpty() && filterRating != -1) {
            books = bookService.searchBooks(filterName, filterRating);
        } else {
            books = bookService.listAll();
        }


        WebContext context = new WebContext(webExchange);
        context.setVariable("books", books);

        springTemplateEngine.process("listBooks.html", context, resp.getWriter());
    }



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String filterName = req.getParameter("filterName");
        String filterRating = req.getParameter("filterRating");

    //String.format("filterName=%s&filterRating=%s", filterName, filterRating);

        resp.sendRedirect("/?"+"filterName="+filterName+"&filterRating="+filterRating);
    }





}
