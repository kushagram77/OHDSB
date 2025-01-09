package com.yash.ohsb.controller;



import com.yash.ohsb.domain.Cart;
import com.yash.ohsb.domain.User;
import com.yash.ohsb.service.BillService;
import com.yash.ohsb.service.CartService;
import com.yash.ohsb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {

    private final BillService billService;
    private final CartService cartService;
    private final UserService userService;

    @Autowired
    public BillController(BillService billService, CartService cartService, UserService userService) {
        this.billService = billService;
        this.cartService = cartService;
        this.userService = userService;
    }

    @GetMapping("/generate/{userId}")
    public ResponseEntity<byte[]> generateBill(@PathVariable Integer userId) {
        try {
            // Get cart and user details
            Cart cart = cartService.getOrCreateCart(userId);
            User user = userService.findById(userId);

            if (user == null) {
                return ResponseEntity.notFound().build();
            }

            // Generate PDF
            byte[] pdfContent = billService.generateBill(cart, user);

            // Set up response headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", "payment-receipt.pdf");

            return new ResponseEntity<>(pdfContent, headers, HttpStatus.OK);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}