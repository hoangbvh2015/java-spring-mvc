package com.sowhat.shopacc.controllers.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.view.RedirectView;

import com.sowhat.shopacc.domain.Product;
import com.sowhat.shopacc.service.ProductService;
import com.sowhat.shopacc.service.UploadService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequestMapping("/admin")
public class ProductController {

    private final ProductService productService;
    private final UploadService uploadService;

    public ProductController(ProductService productService, UploadService uploadService) {
        this.productService = productService;
        this.uploadService = uploadService;
    }

    @GetMapping("/products")
    public String getProductPage(Model model) {
        model.addAttribute("products", this.productService.getAllProducts());
        return "admin/product/table-products";
    }

    @GetMapping("/product/{id}")
    public String getCreateProductPage(@PathVariable long id, Model model) {
        model.addAttribute("product", this.productService.getProductById(id));
        return "admin/product/detail";
    }

    @GetMapping("/product/{id}/edit")
    public String getEditProductPage(@PathVariable long id, Model model) {
        Product product = this.productService.getProductById(id);
        if (product == null) {
            return "redirect:/admin/products";
        }

        model.addAttribute("product", product);
        return "admin/product/upsert";
    }

    @GetMapping("/product/create")
    public String getCreateProductPage(Model model) {
        model.addAttribute("product", new Product());
        return "admin/product/upsert";
    }

    @PostMapping("/product/create")
    public String upsertProduct(@ModelAttribute("product") @Valid Product product, BindingResult result,
            @RequestParam("prodImg") MultipartFile image) {
        System.out.println(product);
        List<FieldError> errors = result.getFieldErrors();
        for (FieldError error : errors) {
            System.out.println(error.getDefaultMessage());
        }
        if (errors.size() > 0) {
            return "admin/product/upsert";
        }
        if (!image.isEmpty()) {
            String imageFileName = this.uploadService.uploadFile(image, "products");
            product.setImage(imageFileName);
        }
        this.productService.upsertProduct(product);
        return "redirect:/admin/products";
    }

}
