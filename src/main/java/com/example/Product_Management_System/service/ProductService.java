package com.example.Product_Management_System.service;
import com.example.Product_Management_System.model.Product;
import com.example.Product_Management_System.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getInstockProducts() {
        return productRepository.findByInstockTrue();
    }

    public List<Product> getProductbyCategoryName(String name) {
        return productRepository.findByCategoryIgnoreCase(name);
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> getProductRange(BigDecimal min, BigDecimal max) {
        return productRepository.findByPriceBetween(min, max);
    }

    public String deleteById(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return "Product with ID " + id + " deleted successfully.";
        } else {
            return "Product with ID " + id + " not found.";
        }
    }
}
