package com.example.Product_Management_System.controller;

import com.example.Product_Management_System.service.ProductService;
import com.example.Product_Management_System.model.Product;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/category/{categoryName}")
    public List<Product> getProductByCategoryName(@PathVariable String categoryName) {
        return productService.getProductbyCategoryName(categoryName);
    }

    @GetMapping("/in-stock")
    public List<Product> getInstockProducts() {
        return productService.getInstockProducts();
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        return productService.deleteById(id);
    }

    @GetMapping("/search")
    public List<Product> searchByName(@RequestParam String name) {
        return productService.searchByName(name);
    }


    @GetMapping("/price-range")
    public List<Product> getProductRange(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return productService.getProductRange(min, max);
    }
}
