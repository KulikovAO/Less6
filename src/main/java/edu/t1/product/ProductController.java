package edu.t1.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/findAll")
    public List<Product> findAll() {
        return productService.findAll();
    }

    @GetMapping("/findProductByUserId")
    public List<Product> findProductByUserId(@PathVariable Long userId) {
        return productService.findProductByUserId(userId);
    }

    @GetMapping("/findProductById")
    public Product findProductById(@PathVariable Long prodId) {
        return productService.findProductById(prodId);
    }
}
