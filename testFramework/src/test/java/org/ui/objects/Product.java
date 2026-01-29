package org.ui.objects;

import lombok.Getter;

import java.util.List;

@Getter
public class Product {
    private String name;
    private double price;
    private String description;

    public Product(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public Product() {

    }

    @Override
    public String toString() {
        return "Product Name :" + name + '\'' +
                "Price=" + price +  '\'' +
                "Product Description=" + description + "]";
    }

    public double calculateTotalPrice(List<Product> products) {
        double total = 0.0;

        if (products == null) {
            return total;
        }

        for (Product product : products) {
            if (product != null) {
                total += product.getPrice();
            }
        }
        return total;
    }
}
