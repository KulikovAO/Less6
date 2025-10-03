package edu.t1;

import edu.t1.product.Product;
import edu.t1.product.ProductService;
import edu.t1.user.User;
import edu.t1.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MyRun implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Override
    public void run (String... args) throws Exception {
        userService.createUser("Kurchatov");

        // Получение всех пользователей
        System.out.println("All users: " + userService.findAll());

        // Получение одного пользователя
        User user = userService.findByUsername("Kurchatov");
        if (user != null) {
            System.out.println("Found user: " + user.getUsername());
        }

        //Update
        assert user != null;
        User updateUser = userService.updateUser(user.getUsername(), "Kurchatov Andrey");
        System.out.println("Update user: " + user.getUsername() + " --> " + "Kurchatov Andrey");
        System.out.println("All users: " + userService.findAll());

        // Удаление пользователя
        userService.deleteUser(updateUser.getId());
        System.out.println("User with name " + updateUser.getUsername() + " deleted.");

        System.out.println("All users: " + userService.findAll());


        System.out.println("_______________________");

        productService.createProduct("40817810", 1000.0, "CARD", userService.findByUsername("Maksimov"));

        System.out.println("All products: " + productService.findAll().toString());

        // Поиск продукта по userId
        List<Product> products = productService.findProductByUserId(userService.findByUsername("Maksimov").getId());
        System.out.println("Product by userId " + userService.findByUsername("Maksimov").getId() + ": " + products);

        // Поиск продукта по productId
        System.out.println("Product by ID " + productService.findProductById(products.getFirst().getId()));

    }
}
