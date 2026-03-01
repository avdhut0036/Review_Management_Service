package org.example;

import org.example.pojo.ProductReviewPojo;
import org.example.service.ProductInfoService;

public class Main {
    /**
     * Requirement is like
     * you have one service which ProductService which will give details about the product from DB
     * this service has it's own database.
     *
     * you have a service which is ReviewService which will give the reviews based on the productId
     *
     * you have service ProductInfoService which will have rest call to those both services and
     * get the data and combine them and send back as response same as in the shopping cart.
     * @param args
     */
    public static void main(String[] args) {
        ProductInfoService productInfoService = new ProductInfoService();
        ProductReviewPojo productReview = productInfoService.getProductReview(10);

        System.out.println("productReview = " + productReview);
    }
}