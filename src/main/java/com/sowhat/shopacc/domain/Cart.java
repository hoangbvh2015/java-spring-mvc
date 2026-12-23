package com.sowhat.shopacc.domain;

import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "carts")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "cart")
    private List<CartProductDetail> cartProductDetails;

    private int sum;

    public Cart() {
    }

    public Cart(long id, User user, List<CartProductDetail> cartProductDetails, int sum) {
        this.id = id;
        this.user = user;
        this.cartProductDetails = cartProductDetails;
        this.sum = sum;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<CartProductDetail> getCartProductDetails() {
        return cartProductDetails;
    }

    public void setCartProductDetails(List<CartProductDetail> cartProductDetails) {
        this.cartProductDetails = cartProductDetails;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }
    

    

}
