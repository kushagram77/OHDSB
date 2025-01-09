package com.yash.ohsb.serviceimpl;

import com.yash.ohsb.domain.Cart;
import com.yash.ohsb.domain.CartItem;
import com.yash.ohsb.domain.Product;
import com.yash.ohsb.domain.User;
import com.yash.ohsb.repository.CartRepository;
import com.yash.ohsb.repository.CartItemRepository;
import com.yash.ohsb.repository.ProductRepository;
import com.yash.ohsb.repository.UserRepository;
import com.yash.ohsb.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Autowired
    public CartServiceImpl(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            UserRepository userRepository,
            ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Cart getOrCreateCart(Integer userId) {
        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

//    @Transactional
//    public Cart addItemToCart(Integer userId, Integer productId) {
//        Cart cart = getOrCreateCart(userId);
//        Product product = productRepository.findById(productId)
//                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
//
//        Optional<CartItem> existingItem = cart.getItems().stream()
//                .filter(item -> item.getProduct().getId() == product.getId())  // Changed to use == for primitive comparison
//                .findFirst();
//
//        if (existingItem.isPresent()) {
//            CartItem item = existingItem.get();
//            item.setQuantity(item.getQuantity() + 1);
//            cartItemRepository.save(item);
//        } else {
//            CartItem newItem = new CartItem();
//            newItem.setCart(cart);
//            newItem.setProduct(product);
//            newItem.setQuantity(1);
//            newItem.setPrice(108);  // Using product's actual price
//            cart.getItems().add(cartItemRepository.save(newItem));
//        }
//
//        updateCartTotal(cart);
//        return cartRepository.save(cart);
//    }

    @Transactional
    public Cart addItemToCart(Integer userId, Integer productId) {
        Cart cart = getOrCreateCart(userId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId() == product.getId())
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + 1);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(1);
            newItem.setPrice(product.getPrice().doubleValue());  // Convert BigDecimal to double
            cart.getItems().add(cartItemRepository.save(newItem));
        }

        updateCartTotal(cart);
        return cartRepository.save(cart);
    }

    @Transactional
    public Cart removeItemFromCart(Integer userId, Integer itemId) {
        Cart cart = getOrCreateCart(userId);
        cart.getItems().removeIf(item -> item.getId() == itemId);  // Changed to use == for primitive comparison
        cartItemRepository.deleteById(itemId);
        updateCartTotal(cart);
        return cartRepository.save(cart);
    }

    @Transactional
    public Cart updateItemQuantity(Integer userId, Integer itemId, Integer quantity) {
        if (quantity < 1) {
            return removeItemFromCart(userId, itemId);
        }

        Cart cart = getOrCreateCart(userId);
        cart.getItems().stream()
                .filter(item -> item.getId() == itemId)  // Changed to use == for primitive comparison
                .findFirst()
                .ifPresent(item -> {
                    item.setQuantity(quantity);
                    cartItemRepository.save(item);
                });

        updateCartTotal(cart);
        return cartRepository.save(cart);
    }

//    public  void updateCartTotal(Cart cart) {
//        double total = cart.getItems().stream()
//                .mapToDouble(item -> item.getPrice() * item.getQuantity())
//                .sum();
//        cart.setTotal(total);
//    }
public void updateCartTotal(Cart cart) {
    double total = cart.getItems().stream()
            .mapToDouble(item -> item.getPrice() * item.getQuantity())
            .sum();
    cart.setTotal(total);
}
}