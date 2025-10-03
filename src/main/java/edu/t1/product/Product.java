package edu.t1.product;

import edu.t1.user.User;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accNum;
    private double balance;
    private String productType;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Product() {
    }

    public Product(String accNum, double balance, String productType, User user) {
        this.accNum = accNum;
        this.balance = balance;
        this.productType = productType;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String toString() {
        return "id = " + id + ", productType = " + productType;
    }
}
