package com.sowhat.shopacc.controllers.client;

import java.lang.StackWalker.Option;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sowhat.shopacc.domain.Cart;
import com.sowhat.shopacc.domain.CartProductDetail;
import com.sowhat.shopacc.domain.Product;
import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.service.CartProductDetailService;
import com.sowhat.shopacc.service.CartService;
import com.sowhat.shopacc.service.ProductService;
import com.sowhat.shopacc.service.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final ProductService productService;
    private final UserService userService;
    private final CartProductDetailService cartProductDetailService;

    public CartController(CartService cartService, ProductService productService, UserService userService,
            CartProductDetailService cartProductDetailService) {
        this.cartService = cartService;
        this.productService = productService;
        this.userService = userService;
        this.cartProductDetailService = cartProductDetailService;
    }

    @GetMapping("/detail")
    public String getCartPage(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = this.userService.getUserByEmail(email);
        Cart cart = this.cartService.findCartByUserId(user.getId());
        List<CartProductDetail> cartProductDetails = cart.getCartProductDetails();
        model.addAttribute("cart", cart);
        model.addAttribute("cartProductDetails", cartProductDetails);
        model.addAttribute("totalPrice", cart.calculateTotalPrice());
        return "client/cart/index";
    }

    @PostMapping("/add")
    public String addProductToCart(@RequestParam("productId") Long productId, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        cartService.addProductToCart(authentication.getName(), productId);
        return "redirect:/";
    }

    @PostMapping("/increase")
    public String deleteProduct(@RequestParam("cartProductDetailId") long cartProductDetailId,
            Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        cartService.deleteProduct(authentication.getName(), cartProductDetailId);
        return "redirect:/cart/detail";
    }

    @PostMapping("/increase")
    public String increaseProductQuantity(@RequestParam("cartProductDetailId") long cartProductDetailId,
            Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        cartService.increaseProductQuantity(authentication.getName(), cartProductDetailId);
        return "redirect:/cart/detail";
    }

    @PostMapping("/decrease")
    public String decreaseProductQuantity(@RequestParam("cartProductDetailId") long cartProductDetailId,
            Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        cartService.decreaseProductQuantity(authentication.getName(), cartProductDetailId);
        return "redirect:/cart/detail";
    }

}
