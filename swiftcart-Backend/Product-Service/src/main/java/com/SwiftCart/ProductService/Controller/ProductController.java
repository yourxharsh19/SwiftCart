package com.SwiftCart.ProductService.Controller;

import com.SwiftCart.ProductService.Model.Product;
import com.SwiftCart.ProductService.Service.ProductService;
import com.SwiftCart.ProductService.Dao.Response; // your custom Response class
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Get all products
    @GetMapping("/products")
    public ResponseEntity<Response> getProducts() {
        List<Product> products = productService.getAllProducts();

        if (products.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new Response("No products found", null));
        }

        return ResponseEntity
                .ok(new Response("Products fetched successfully", products));
    }

    // Get product by ID
    @GetMapping("/products/id/{id}")
    public ResponseEntity<Response> getProductById(@PathVariable UUID id) {
        Product product = productService.getProductById(id);

        if (product == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new Response("Product not found", null));
        }

        return ResponseEntity.ok(new Response("Product fetched successfully", product));
    }

    // Get product by slug
    @GetMapping("/products/slug/{slug}")
    public ResponseEntity<Response> getProductBySlug(@PathVariable String slug) {
        Product product = productService.getProductBySlug(slug);

        if (product == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new Response("Product not found", null));
        }

        return ResponseEntity.ok(new Response("Product fetched successfully", product));
    }

    // Get products by brand
    @GetMapping("/products/brand/{brand}")
    public ResponseEntity<Response> getProductsByBrand(@PathVariable String brand) {
        List<Product> products = productService.getProductByBrand(brand);

        if (products.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new Response("No products found for brand: " + brand, null));
        }

        return ResponseEntity.ok(new Response("Products fetched successfully", products));
    }

    // Create product
    @PostMapping("/admin/products")
    public ResponseEntity<Response> createProduct(@RequestBody Product product) {
        Product createdProduct = productService.createProduct(product);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new Response("Product created successfully", createdProduct));
    }

    // Update product
    @PutMapping("/admin/products/{id}")
    public ResponseEntity<Response> updateProduct(@PathVariable UUID id, @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);

        if (updatedProduct == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new Response("Product not found with ID: " + id, null));
        }

        return ResponseEntity.ok(new Response("Product updated successfully", updatedProduct));
    }

    // Delete product
    @DeleteMapping("/admin/products/{id}")
    public ResponseEntity<Response> deleteProduct(@PathVariable UUID id) {
        Product product = productService.getProductById(id);

        if (product == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new Response("Product not found with ID: " + id, null));
        }

        productService.deleteProduct(id);
        return ResponseEntity.ok(new Response("Product deleted successfully", null));
    }
}
