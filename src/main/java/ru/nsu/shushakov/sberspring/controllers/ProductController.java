package ru.nsu.shushakov.sberspring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.nsu.shushakov.sberspring.services.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.findAllProducts());
        return "product_list";
    }

    @GetMapping("/{id}")
    public String viewBuilds(@PathVariable Long id, Model model) {
        var product = productService.getProductById(id);
        var builds = productService.getBuildsForProduct(id);

        model.addAttribute("product", product);
        model.addAttribute("builds", builds);
        return "build_list";
    }
}
