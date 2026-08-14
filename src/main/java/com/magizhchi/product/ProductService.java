package com.magizhchi.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    ProductRepository repository;

    // Add Product
    public ProductModel addProduct(ProductModel product) {
        return repository.save(product);
    }

    // Get Product by ID
    public ProductModel getProductById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Get All Products
    public List<ProductModel> getAllProducts() {
        return repository.findAll();
    }

    // Update Product
    public ProductModel updateProduct(int id, ProductModel product) {

        ProductModel existingProduct = repository.findById(id).orElse(null);

        if (existingProduct != null) {

            existingProduct.setName(product.getName());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setQuantity(product.getQuantity());

            return repository.save(existingProduct);
        }

        return null;
    }
}