package com.yash.ohsb.service;

import com.yash.ohsb.domain.Cart;

public interface CartService {
    public Cart getOrCreateCart(Integer userId);
    public Cart removeItemFromCart(Integer userId, Integer itemId);
    public Cart updateItemQuantity(Integer userId, Integer itemId, Integer quantity);
   public  void updateCartTotal(Cart cart);
    public Cart addItemToCart(Integer userId,Integer  productId);
}
