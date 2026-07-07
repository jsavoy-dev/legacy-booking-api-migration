package com.example.demo.services;

import com.example.demo.entities.Cart;
import com.example.demo.entities.CartItem;
import com.example.demo.entities.Customer;

import java.util.Set;

public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

    // Getters
    public Customer getCustomer() {
        return customer;
    }

    public Cart getCart() {
        return cart;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }
}
