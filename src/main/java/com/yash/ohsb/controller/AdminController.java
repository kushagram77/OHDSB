package com.yash.ohsb.controller;

import com.yash.ohsb.domain.User;
//import com.yash.ohsb.domain.Order;
import com.yash.ohsb.domain.Product;
//import com.yash.ohsb.domain.ProductReview;
import com.yash.ohsb.enums.UserRole;
import com.yash.ohsb.service.AdminService;
import com.yash.ohsb.service.ProductService;
import com.yash.ohsb.service.UserService;
//import com.yash.ohsb.service.OrderService;
//import com.yash.ohsb.service.ProductReviewService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    private final ProductService productService;
    private final UserService userService;
//    private final ProductReviewService reviewService;
//    private final OrderService orderService;

    @Autowired
    public AdminController(AdminService adminService,
                           ProductService productService,
                           UserService userService
                          // ProductReviewService reviewService,
                          // OrderService orderService
                            ) {
        this.adminService = adminService;
        this.productService = productService;
        this.userService = userService;
//        this.reviewService = reviewService;
//        this.orderService = orderService;
    }

    @GetMapping("/testing")
    public String test() {
        return "working admin api";
    }

    @GetMapping("/buyers")
    public ResponseEntity<List<User>> getAllBuyers() {
        return new ResponseEntity<>(adminService.getAllBuyers(), HttpStatus.OK);
    }

    @GetMapping("/sellers")
    public ResponseEntity<List<User>> getAllSellers() {
        return new ResponseEntity<>(adminService.getAllSellers(), HttpStatus.OK);
    }

    @PutMapping("/sellers/{id}/approve")
    public ResponseEntity<?> approveSeller(@PathVariable Long id) {
        try {
            User seller = userService.findById(Math.toIntExact(id));
            if (seller != null && seller.getRole() == UserRole.REQUESTEDSELLER) {
                seller.setRole(UserRole.SELLER);
                User updatedSeller = userService.update(seller);
                return new ResponseEntity<>(updatedSeller, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Invalid seller or seller already approved",
                        HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error approving seller: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/sellers/{id}/reject")
    public ResponseEntity<?> rejectSeller(@PathVariable Long id) {
        try {
            User seller = userService.findById(Math.toIntExact(id));
            if (seller != null) {
                userService.delete(Math.toIntExact(id));
                return new ResponseEntity<>("Seller rejected successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Seller not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error rejecting seller: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/users/{id}/block")
    public ResponseEntity<?> blockUser(@PathVariable Long id) {
        try {
            User user = userService.findById(Math.toIntExact(id));
            if (user != null) {
                System.out.println("IN blockUser controller");
                //userService.blockUser(Math.toIntExact(id));
                userService.delete(Math.toIntExact(id));
                return new ResponseEntity<>("User blocked successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error blocking user: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

//    @GetMapping("/products/{id}")
//    public ResponseEntity<?> getProduct(@PathVariable Long id) {
//        Product product = productService.getProductById(id);
//        if (product != null) {
//            return new ResponseEntity<>(product, HttpStatus.OK);
//        }
//        return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
//    }

//    @PutMapping("/products/{id}")
//    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody Product product) {
//        try {
//            product.setId(Math.toIntExact(id));
//            Product updatedProduct = productService.updateProduct(product);
//            return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>("Error updating product: " + e.getMessage(),
//                    HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

//    @GetMapping("/orders")
//    public ResponseEntity<List<Order>> getAllOrders() {
//        return new ResponseEntity<>(orderService.findAll(), HttpStatus.OK);
//    }
//
//    @PutMapping("/orders/{id}/status")
//    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestBody String status) {
//        try {
//            orderService.updateOrderStatus(id, status);
//            return new ResponseEntity<>("Order status updated successfully", HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>("Error updating order status: " + e.getMessage(),
//                    HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    @GetMapping("/reviews")
//    public ResponseEntity<List<ProductReview>> getAllReviews() {
//        return new ResponseEntity<>(reviewService.getAllReviews(), HttpStatus.OK);
//    }
//
//    @PutMapping("/reviews/{id}/approve")
//    public ResponseEntity<?> approveReview(@PathVariable Long id) {
//        try {
//            reviewService.approveReview(id);
//            return new ResponseEntity<>("Review approved successfully", HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>("Error approving review: " + e.getMessage(),
//                    HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
}