package com.sowhat.shopacc.controllers.client;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ItemController {
    
    @GetMapping("/product/{id}")
    public String getProductDetail(@PathVariable Long id) {
        return "client/product/detail";
    }

}
