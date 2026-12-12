package com.sowhat.shopacc.controllers.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

import com.sowhat.shopacc.domain.Product;
import com.sowhat.shopacc.service.ProductService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequestMapping("/admin")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String getProductPage(Model model) {
        model.addAttribute("products", this.productService.getAllProduct());
        return "admin/product/table-products";
    }

    @GetMapping("/product/{id}")
    public String getCreateProductPage(@PathVariable long id, Model model) {
        model.addAttribute("product", this.productService.geProductById(id));
        return "admin/product/detail";
    }

    @GetMapping("/product/{id}/edit")
    public String getEditProductPage(@PathVariable long id, Model model) {
        model.addAttribute("product", this.productService.geProductById(id));
        return "admin/product/upsert";
    }

    @GetMapping("/product/create")
    public String getCreateProductPage(Model model) {
        model.addAttribute("product", new Product());
        return "admin/product/upsert";
    }

    @PostMapping("/product/create")
    public RedirectView createProduct(@ModelAttribute("product") Product product, Model model) {
        System.out.println(product);
        this.productService.addProduct(product);
        final RedirectView redirectView = new RedirectView("/admin/products");
        return redirectView;
    }

}
