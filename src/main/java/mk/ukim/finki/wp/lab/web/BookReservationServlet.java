package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "BookReservationServlet", urlPatterns = "/bookReservation")

public class BookReservationServlet extends HttpServlet {
    private final SpringTemplateEngine springTemplateEngine;
    private final BookReservationService bookReservationService;

    public BookReservationServlet(SpringTemplateEngine springTemplateEngine, BookReservationService bookReservationService) {
        this.springTemplateEngine = springTemplateEngine;
        this.bookReservationService = bookReservationService;
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException, IOException {
        IWebExchange webExchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);

        String bookTitle = req.getParameter("bookTitle");
        String readerName = req.getParameter("readerName");
        String numofCopies = req.getParameter("numOfCopies");


        WebContext context = new WebContext(webExchange);
        context.setVariable("readerName", readerName);
        context.setVariable("ipAddress", req.getRemoteAddr());
        context.setVariable("bookTitle", bookTitle);
        context.setVariable("numOfCopies", numofCopies);



        springTemplateEngine.process("reservationConformation.html", context, resp.getWriter());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String bookTitle = request.getParameter("bookTitle");
        String readerName = request.getParameter("readerName");
        String readerAddress = request.getParameter("readerAddress");
        int numberOfCopies = Integer.parseInt(request.getParameter("numCopies"));

        BookReservation bookReservation = bookReservationService.placeReservation(bookTitle, readerName, readerAddress, numberOfCopies);

        String params = String.format("bookTitle=%s&readerName=%s&readerAddress=%s&numberOfCopies=%s",
                bookReservation.getBookTitle(), bookReservation.getReaderName(), bookReservation.getReaderAddress(), bookReservation.getNumberOfCopies());

        //List<String> lastViewed = new ArrayList<>();
       // Object lastViewedSessionObject = request.getSession().getAttribute("lastViewed");
       // if(lastViewedSessionObject != null) {
        //    lastViewed = (List<String>) lastViewedSessionObject;
        //    if(lastViewed.size() >= MAX_RECENTLY_VIEWED) {
        //        lastViewed.removeLast();
         //   }
       // }
      //  lastViewed.addFirst(bookReservation.getBookTitle());
       // request.getSession().setAttribute("lastViewed", lastViewed);

        response.sendRedirect("/bookReservation?" + params);
    }
}
