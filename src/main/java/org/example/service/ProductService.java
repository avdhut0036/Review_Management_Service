package org.example.service;

import org.example.pojo.Product;

public class ProductService {

    public Product getProduct(int productId) {

        Product product =
                switch(productId) {
            case 1 ->
                new Product(1,"Dell Vostro","Desktop","12.5 inch screen");
            case 2 ->
                new Product(2,"Lenovo IdeaPad","Laptop","12-gb ram, 2TB Hard-Disk");
            case 3 ->
                new Product(3,"LG","Desktop","Monitor with 12.5 inch screen");
            default ->
                new Product();
        };

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return product;
    }
}
