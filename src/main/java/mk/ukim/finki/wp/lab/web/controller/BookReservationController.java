package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookReservationController {

    private final BookReservationService reservationService;

    public BookReservationController(BookReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/bookReservation")
    public String reserve(@RequestParam String bookTitle,
                          @RequestParam String readerName,
                          @RequestParam String readerAddress,
                          @RequestParam int numCopies,
                          HttpServletRequest request,
                          Model model) {
        String clientIp = request.getRemoteAddr();
        BookReservation reservation = reservationService.placeReservation(bookTitle, readerName, readerAddress, numCopies);

        model.addAttribute("reservation", reservation);
        model.addAttribute("clientIp", clientIp);
        return "reservationConfirmation";
    }
}
