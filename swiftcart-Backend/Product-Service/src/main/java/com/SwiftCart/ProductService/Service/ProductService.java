package com.SwiftCart.ProductService.Service;

import com.SwiftCart.ProductService.Model.Product;
import com.SwiftCart.ProductService.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    //        return List.of(
//                new Product() {{
//                    setId(UUID.randomUUID());
//                    setName("Nike Air Zoom Pegasus 40");
//                    setSlug("nike-air-zoom-pegasus-40");
//                    setImages(new String[]{"nike1.jpg", "nike2.jpg"});
//                    setBrand("Nike");
//                    setDescription("Lightweight running shoes with responsive cushioning.");
//                    setPrice(9999.00);
//                    setRating(4.5);
//                    setRatingCount(234);
//                    setFeatured(true);
//                    setCreatedAt(LocalDateTime.now());
//                    setStock(120);
//                }},
//                new Product() {{
//                    setId(UUID.randomUUID());
//                    setName("Apple iPhone 15 Pro");
//                    setSlug("apple-iphone-15-pro");
//                    setImages(new String[]{"iphone15-1.jpg", "iphone15-2.jpg"});
//                    setBrand("Apple");
//                    setDescription("Latest iPhone with A17 Bionic chip and titanium build.");
//                    setPrice(134999.00);
//                    setRating(4.8);
//                    setRatingCount(5421);
//                    setFeatured(true);
//                    setCreatedAt(LocalDateTime.now());
//                    setStock(50);
//                }},
//                new Product() {{
//                    setId(UUID.randomUUID());
//                    setName("Samsung 4K Smart TV 55-inch");
//                    setSlug("samsung-4k-tv-55");
//                    setImages(new String[]{"samsungtv1.jpg"});
//                    setBrand("Samsung");
//                    setDescription("55-inch 4K UHD Smart TV with HDR10+ and Dolby Atmos.");
//                    setPrice(45999.00);
//                    setRating(4.6);
//                    setRatingCount(1890);
//                    setFeatured(false);
//                    setCreatedAt(LocalDateTime.now());
//                    setStock(35);
//                }}
//        );
//    }


    // Create product
    public Product createProduct(Product product) {
//        product.setCreatedAt(LocalDateTime.now());
        // Ensure new entity is persisted, not merged
        product.setId(null);
        return productRepository.save(product);
    }

    // Get product by ID
    public Product getProductById(UUID id) {
        //  Optional<Product> product= productRepository.findById(id);
//        if(product.isPresent()){
//            return product.get();
//        }
//        return null;
        return productRepository.findById(id).orElse(null);
    }


    // Get product by Slug
    public Product getProductBySlug(String slug) {

        return productRepository.findBySlug(slug).orElse(null);
    }

    // Get product(s) by Brand
    public List<Product> getProductByBrand(String brand) {
      return productRepository.findAllByBrand(brand);
    }

    // Update product
    public Product updateProduct(UUID id, Product updatedProduct) {
        Optional<Product> existingProductOpt = productRepository.findById(id);
        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();

            existingProduct.setName(updatedProduct.getName());
            existingProduct.setSlug(updatedProduct.getSlug());
            existingProduct.setImages(updatedProduct.getImages());
            existingProduct.setBrand(updatedProduct.getBrand());
            existingProduct.setDescription(updatedProduct.getDescription());
            existingProduct.setPrice(updatedProduct.getPrice());
            existingProduct.setRating(updatedProduct.getRating());
            existingProduct.setRatingCount(updatedProduct.getRatingCount());
            existingProduct.setFeatured(updatedProduct.isFeatured());
            existingProduct.setStock(updatedProduct.getStock());

            return productRepository.save(existingProduct);
        }
        return null;
    }

    // Delete product
    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
    }
}
