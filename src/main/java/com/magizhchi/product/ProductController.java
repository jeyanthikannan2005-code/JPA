package com.magizhchi.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    ProductService service;

    // Add Product
    @PostMapping
    public ProductModel addProduct(@RequestBody ProductModel product) {
        return service.addProduct(product);
    }

    // Get Product by ID
    @GetMapping("/{id}")
    public ProductModel getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // Get All Products
    @GetMapping
    public List<ProductModel> getAllProducts() {
        return service.getAllProducts();
    }

    // Update Product
    @PutMapping("/{id}")
    public ProductModel updateProduct(
            @PathVariable int id,
            @RequestBody ProductModel product) {

        return service.updateProduct(id, product);
    }
}