package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElseThrow();
    }

    @Override
    public Product updateProduct(Long id, Product product) {

        Product existing = productRepo.findById(id).orElseThrow();

        existing.setProductName(product.getProductName());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());

        return productRepo.save(existing);
    }


    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepo.findByCategory_CategoryName(categoryName);
    }

    @Override
    public List<Product> getProductByName(String productName) {
        return productRepo.findByProductName(productName);
    }

    @Override
    public Page<Product> getAllProducts(Pageable pageable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllProducts'");
    }
}

