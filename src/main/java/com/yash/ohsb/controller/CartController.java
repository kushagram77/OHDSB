
package com.yash.ohsb.controller;

import com.yash.ohsb.domain.Cart;
import com.yash.ohsb.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import  com.yash.ohsb.dto.CartDTO;
import com.yash.ohsb.dto.CartItemDTO;
import  com.yash.ohsb.domain.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }


    @GetMapping("/test")
    public String testing(){
        return "IN cart test";
    }
    @GetMapping("/{userId}")
    public ResponseEntity<CartDTO> getCart(@PathVariable Integer userId) {
        try {
            Cart cart = cartService.getOrCreateCart(userId);
            CartDTO cartDTO = convertToDTO(cart);
            return ResponseEntity.ok(cartDTO);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private CartDTO convertToDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setUserId(Math.toIntExact(cart.getUser().getId()));
        dto.setTotal(BigDecimal.valueOf(cart.getTotal()));

        List<CartItemDTO> itemDTOs = cart.getItems().stream()
                .map(item -> {
                    CartItemDTO itemDTO = new CartItemDTO();
                    Product product = item.getProduct();

                    itemDTO.setId(item.getId());
                    itemDTO.setProductId(product.getId());
                    itemDTO.setName(product.getName());
                    itemDTO.setBrand(product.getBrand());
                    itemDTO.setPrice(product.getPrice());
                    itemDTO.setQuantity(item.getQuantity());
                    itemDTO.setDescription(product.getDescription());
                    itemDTO.setImageData(product.getImageData());
                    itemDTO.setImageType(product.getImageType());

                    return itemDTO;
                })
                .collect(Collectors.toList());

        dto.setItems(itemDTOs);
        return dto;
    }

//    @PostMapping("/{userId}/add/{productId}")
//    public ResponseEntity<Cart> addToCart(
//            @PathVariable Integer userId,
//            @PathVariable Integer productId) {
//        return ResponseEntity.ok(cartService.addItemToCart(userId, productId));
//
//
//
//    }
//
//    @DeleteMapping("/{userId}/item/{itemId}")
//    public ResponseEntity<Cart> removeFromCart(
//            @PathVariable Integer userId,
//            @PathVariable Integer itemId) {
//        return ResponseEntity.ok(cartService.removeItemFromCart(userId, itemId));
//    }
//
//    @PutMapping("/{userId}/item/{itemId}")
//    public ResponseEntity<Cart> updateItemQuantity(
//            @PathVariable Integer userId,
//            @PathVariable Integer itemId,
//            @RequestBody Integer quantity) {
//        return ResponseEntity.ok(cartService.updateItemQuantity(userId, itemId, quantity));
//    }
@PostMapping("/{userId}/add/{productId}")
public ResponseEntity<CartDTO> addToCart(
        @PathVariable Integer userId,
        @PathVariable Integer productId) {
    Cart cart = cartService.addItemToCart(userId, productId);
    return ResponseEntity.ok(convertToDTO(cart));
}

    @DeleteMapping("/{userId}/item/{itemId}")
    public ResponseEntity<CartDTO> removeFromCart(
            @PathVariable Integer userId,
            @PathVariable Integer itemId) {
        Cart cart = cartService.removeItemFromCart(userId, itemId);
        return ResponseEntity.ok(convertToDTO(cart));
    }

    @PutMapping("/{userId}/item/{itemId}")
    public ResponseEntity<CartDTO> updateItemQuantity(
            @PathVariable Integer userId,
            @PathVariable Integer itemId,
            @RequestBody Integer quantity) {
        Cart cart = cartService.updateItemQuantity(userId, itemId, quantity);
        return ResponseEntity.ok(convertToDTO(cart));
    }
}