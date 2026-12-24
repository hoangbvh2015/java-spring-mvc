package com.sowhat.shopacc.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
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

    // CascadeType.PERSIST: Khi Cart chưa có trong DB (hoặc đang managed
    // trongtransaction) và
    // bạn add CartProductDetail mới vào list rồi save Cart,
    // JPA tự INSERT luôn các dòng CartProductDetail mới.

    // CascadeType.MERGE: Khi Cart (detached/merge) được cập nhật, các thay đổi trên
    // CartProductDetail cũng được merge theo.

    // orphanRemoval = true: Nếu bạn remove một CartProductDetail khỏi
    // cart.getCartProductDetails() (ví dụ xóa sản phẩm khỏi giỏ),
    // JPA sẽ tự DELETE dòng đó khỏi DB khi flush — khác với CascadeType.REMOVE vốn
    // chỉ chạy khi xóa cả Cart.

    @OneToMany(mappedBy = "cart", cascade = { CascadeType.PERSIST, CascadeType.MERGE }, orphanRemoval = true)
    private List<CartProductDetail> cartProductDetails = new ArrayList<>();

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

    public void addDetail(CartProductDetail detail) {
        if (this.cartProductDetails == null) {
            this.cartProductDetails = new ArrayList<>();
        }
        cartProductDetails.add(detail);
        detail.setCart(this);
    }

    public void removeDetail(CartProductDetail detail) {
        cartProductDetails.remove(detail);
        detail.setCart(null);
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public double calculateTotalPrice() {
        if (cartProductDetails == null || cartProductDetails.isEmpty()) {
            return 0.0;
        }
        return cartProductDetails.stream()
                .filter(d -> d.getProduct() != null)
                .mapToDouble(d -> d.getTotal())
                .sum();
    }

}
