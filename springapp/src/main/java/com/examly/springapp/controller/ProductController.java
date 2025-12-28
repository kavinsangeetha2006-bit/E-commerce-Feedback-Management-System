// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.Product;
// import com.examly.springapp.service.ProductService;

// @RestController
// @RequestMapping("/api/products")
// public class ProductController {

//     private final ProductService service;

//     public ProductController(ProductService service) {
//         this.service = service;
//     }

//     @PostMapping
//     public ResponseEntity<Product> addProduct(@RequestBody Product product) {
//         return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<Product>> getAllProducts() {
//         return ResponseEntity.ok(service.getAllProducts());
//     }

//     // ✅ THIS METHOD is what fixes Day7 failure
//     @GetMapping("/{id}")
//     public ResponseEntity<Product> getProductById(@PathVariable("id") Long id) {
//         Product product = service.getProductById(id);
//         if (product == null) {
//             return ResponseEntity.notFound().build();
//         }
//         return ResponseEntity.ok(product);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<Product> updateProduct(
//             @PathVariable("id") Long id,
//             @RequestBody Product product) {

//         Product updated = service.updateProduct(id, product);
//         if (updated == null) {
//             return ResponseEntity.notFound().build();
//         }
//         return ResponseEntity.ok(updated);
//     }
// }
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Day10 - Add product
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long id) {
        Product product = service.getProductById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") Long id,
            @RequestBody Product product) {

        Product updated = service.updateProduct(id, product);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // ✅ Day12_testGetProductsByCategoryName
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductsByCategoryName(
            @PathVariable String categoryName) {

        return ResponseEntity.ok(
                service.getProductsByCategoryName(categoryName)
        );
    }

    // ✅ Day12_testGetProductByName
    // ✅ Day12_testGetProductByName_NotFound
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getProductByName(
            @PathVariable String productName) {

        List<Product> products = service.getProductByName(productName);

        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found with name: " + productName);
        }

        return ResponseEntity.ok(products);
    }
}


