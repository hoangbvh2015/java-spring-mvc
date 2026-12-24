package com.sowhat.shopacc.service;

import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sowhat.shopacc.domain.Cart;
import com.sowhat.shopacc.domain.CartProductDetail;
import com.sowhat.shopacc.domain.Product;
import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.repository.CartProductDetailRepository;
import com.sowhat.shopacc.repository.CartRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartProductDetailRepository cartProductDetailRepository;
    private final UserService userService;
    private final ProductService productService;

    public CartService(
            CartRepository cartRepository,
            CartProductDetailRepository cartProductDetailRepository,
            UserService userService,
            ProductService productService) {
        this.cartRepository = cartRepository;
        this.cartProductDetailRepository = cartProductDetailRepository;
        this.userService = userService;
        this.productService = productService;
    }

    @Transactional
    public void addProductToCart(String userEmail, Long productId) {
        User user = userService.getUserByEmail(userEmail);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userEmail);
        }

        Product product = productService.getProductById(productId);
        if (product == null) {
            return;
        }

        // 1. Lấy hoặc tạo Cart và persist trước để có managed ID
        Cart cart = cartRepository.findByUserId(user.getId());
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cart.setSum(0);
            cart = cartRepository.save(cart);
        }

        // 2. Tìm item đã có trong giỏ (so sánh Long an toàn bằng Objects.equals)
        // CartProductDetail existingDetail = cart.getCartProductDetails().stream()
        // .filter(d -> d.getProduct() != null && Objects.equals(d.getProduct().getId(),
        // productId))
        // .findFirst()
        // .orElse(null);
        CartProductDetail existingDetail = this.cartProductDetailRepository.findByCartIdAndProductId(cart.getId(),
                productId);

        if (existingDetail != null) {
            int currentQty = existingDetail.getQuantity();
            existingDetail.setQuantity(currentQty + 1);
            cartProductDetailRepository.save(existingDetail);
        } else {
            CartProductDetail newDetail = new CartProductDetail();
            newDetail.setProduct(product);
            newDetail.setQuantity(1);
            cart.addDetail(newDetail); // tự set newDetail.setCart(this) và add vào list
            cartProductDetailRepository.save(newDetail);
        }

        // 3. Đồng bộ sum theo tổng quantity thực tế (tránh lệch khi sửa/xóa item)
        int totalQuantity = cart.getCartProductDetails().stream()
                .mapToInt(d -> d.getQuantity())
                .sum();
        cart.setSum(totalQuantity);

        cartRepository.save(cart);
    }

    @Transactional
    public void decreaseProductQuantity(String userEmail, long cartProductDetailId) {
        User user = userService.getRequiredUserByEmail(userEmail);

        // 1. Lấy hoặc tạo Cart và persist trước để có managed ID
        Cart cart = cartRepository.findByUserId(user.getId());
        if (cart == null) {
            return;
        }

        CartProductDetail existingDetail = this.cartProductDetailRepository.findById(cartProductDetailId);
        if (existingDetail == null || existingDetail.getQuantity() == 0) {
            return;
        }

        if (existingDetail.getQuantity() == 1) {
            cart.removeDetail(existingDetail);
        } else {
            existingDetail.setQuantity(existingDetail.getQuantity() - 1);
        }

        int totalQuantity = cart.getCartProductDetails().stream()
                .mapToInt(CartProductDetail::getQuantity)
                .sum();
        cart.setSum(totalQuantity);

        this.cartRepository.save(cart);
    }

    @Transactional
    public void increaseProductQuantity(String userEmail, long cartProductDetailId) {
        User user = userService.getRequiredUserByEmail(userEmail);

        // 1. Lấy hoặc tạo Cart và persist trước để có managed ID
        Cart cart = cartRepository.findByUserId(user.getId());
        if (cart == null) {
            return;
        }

        CartProductDetail existingDetail = this.cartProductDetailRepository.findById(cartProductDetailId);
        if (existingDetail == null || existingDetail.getQuantity() == 0) {
            return;
        }

        existingDetail.setQuantity(existingDetail.getQuantity() + 1);

        int totalQuantity = cart.getCartProductDetails().stream()
                .mapToInt(CartProductDetail::getQuantity)
                .sum();
        cart.setSum(totalQuantity);

        this.cartRepository.save(cart);
    }

    @Transactional
    public void deleteProduct(String userEmail, long cartProductDetailId) {
        User user = userService.getRequiredUserByEmail(userEmail);
        // 1. Lấy hoặc tạo Cart và persist trước để có managed ID
        Cart cart = cartRepository.findByUserId(user.getId());
        if (cart == null) {
            return;
        }

        CartProductDetail existingDetail = this.cartProductDetailRepository.findById(cartProductDetailId);

        if (existingDetail == null || existingDetail.getQuantity() == 0) {
            return;
        }

        cart.removeDetail(existingDetail);

        int totalQuantity = cart.getCartProductDetails().stream()
                .mapToInt(CartProductDetail::getQuantity)
                .sum();
        cart.setSum(totalQuantity);

        this.cartRepository.save(cart);
    }

    public Cart findCartByUserId(Long userId) {
        return this.cartRepository.findByUserId(userId);
    }

    public Cart save(Cart cart) {
        return this.cartRepository.save(cart);
    }
}
