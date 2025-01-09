package com.yash.ohsb.controller;

import com.yash.ohsb.service.CartService;
import com.yash.ohsb.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/cart")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private CartService cartService;

//    @GetMapping("/create-order")
//    public ResponseEntity<Map<String, Object>> createOrder(@RequestParam Integer amount) {
//        try {
//            String orderId = paymentService.createOrder(amount, "INR", "receipt_" + System.currentTimeMillis());
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("orderId", orderId);
//            response.put("amount", amount);
//            response.put("currency", "INR");
//            response.put("key", paymentService.getRazorpayKeyId());
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            Map<String, Object> error = new HashMap<>();
//            error.put("error", e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
//        }
//    }
@GetMapping("/create-order")
public ResponseEntity<?> createOrder(@RequestParam int amount) {
    try {
        // Create a shorter receipt ID using just the first 8 characters of UUID
        String receiptId = "rcpt_" + UUID.randomUUID().toString().substring(0, 8);

        String orderId = paymentService.createOrder(amount, "INR", receiptId);
        Map<String, Object> response = new HashMap<>();
        response.put("orderId", orderId);
        response.put("amount", amount);
        return ResponseEntity.ok(response);
    } catch (Exception e) {
        return ResponseEntity.badRequest()
                .body(Map.of("message", "Order creation failed: " + e.getMessage()));
    }
}
//    @PostMapping("/verify")
//    public ResponseEntity<Map<String, String>> verifyPayment(
//            @RequestParam String razorpay_order_id,
//            @RequestParam String razorpay_payment_id,
//            @RequestParam String razorpay_signature) {
//
//        Map<String, String> response = new HashMap<>();
//
//        try {
//            boolean isValid = paymentService.verifySignature(
//                    razorpay_order_id,
//                    razorpay_payment_id,
//                    razorpay_signature
//            );
//
//            if (isValid) {
//                response.put("status", "success");
//                return ResponseEntity.ok(response);
//            } else {
//                response.put("status", "failed");
//                return ResponseEntity.badRequest().body(response);
//            }
//        } catch (Exception e) {
//            response.put("status", "error");
//            response.put("message", e.getMessage());
//            return ResponseEntity.internalServerError().body(response);
//        }
//    }
@PostMapping("/verify")
public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> request) {
    try {
        String orderId = request.get("razorpay_order_id");
        String paymentId = request.get("razorpay_payment_id");
        String signature = request.get("razorpay_signature");

        // Add validation
        if (orderId == null || paymentId == null || signature == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Missing required payment verification parameters"));
        }

        boolean isValid = paymentService.verifySignature(orderId, paymentId, signature);

        if (isValid) {
            return ResponseEntity.ok().body(Map.of("status", "success"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid signature"));
        }
    } catch (Exception e) {
        return ResponseEntity.badRequest()
                .body(Map.of("message", "Verification failed: " + e.getMessage()));
    }
}
}

