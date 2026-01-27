package com.raiyan.LeatherBackend.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;


    @ManyToOne
    @JoinColumn(name="product_id")
    @JsonBackReference("product-cartItems")
    private Products product;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    @JsonBackReference("cart-cartItems")
    private Cart cart;



    public CartItem(){};

    public CartItem(Cart cart, Products product, int quantity){
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
    }

    public CartItem(Products product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Products getProduct() {
        return product;
    }

    public void setProduct(Products product) {
        this.product = product;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public int getSubtotal(){
        return product.getPrice() * quantity;
    }
}
