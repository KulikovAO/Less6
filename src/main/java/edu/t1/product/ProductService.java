package edu.t1.product;

import edu.t1.user.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public void createProduct (String accNum, double balance, String productType, User user) {
        productRepo.save(new Product(accNum, balance, productType, user));
    }

    public List<Product> findAll() {
        return productRepo.findAll();
    }

    public List<Product> findProductByUserId(Long userId) {
        return productRepo.findByUserId(userId);
    }

    public Product findProductById(Long prodId) {
        return productRepo.findById(prodId).orElse(null);
    }
}
