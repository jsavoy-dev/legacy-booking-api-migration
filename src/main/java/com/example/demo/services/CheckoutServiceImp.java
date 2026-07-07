package com.example.demo.services;

import com.example.demo.dao.CartRepository;
import com.example.demo.dao.CustomerRepository;
import com.example.demo.entities.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImp implements CheckoutService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CheckoutServiceImp(CustomerRepository customerRepository, CartRepository cartRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart cart = purchase.getCart();

        if (cart.getParty_size() <= 0) {
            cart.setParty_size(1);
        }

        BigDecimal packagePrice = BigDecimal.ZERO;
        Set<CartItem> cartItems = purchase.getCartItems();

        if (cartItems != null && !cartItems.isEmpty()) {
            for (CartItem item : cartItems) {
                if (item.getVacation() != null && item.getVacation().getTravel_price() != null) {
                    packagePrice = packagePrice.add(item.getVacation().getTravel_price());
                }

                if (item.getExcursions() != null) {
                    for (Excursion excursion : item.getExcursions()) {
                        if (excursion.getExcursion_price() != null) {
                            packagePrice = packagePrice.add(excursion.getExcursion_price());
                        }
                    }
                }
            }
        }

        cart.setPackage_price(packagePrice);

        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        cart.setStatus(StatusType.ordered);

        if (cartItems != null && !cartItems.isEmpty()) {
            if (cart.getCartItems() == null) {
                cart.setCartItems(new HashSet<>());
            }

            for (CartItem item : cartItems) {
                cart.getCartItems().add(item);
                item.setCart(cart);
            }
        }

        Customer customer = purchase.getCustomer();

        if (customer.getId() != null && customer.getId() > 0) {
            Customer existingCustomer = customerRepository.findById(customer.getId()).orElse(null);
            if (existingCustomer != null) {
                customer = existingCustomer;
            }
        }

        customer.add(cart);

        customerRepository.save(customer);

        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
