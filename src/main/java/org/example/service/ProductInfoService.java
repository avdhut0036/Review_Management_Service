package org.example.service;

import org.example.pojo.Product;
import org.example.pojo.ProductReviewPojo;
import org.example.pojo.Review;

import java.util.concurrent.CompletableFuture;

public class ProductInfoService {

    private ProductService productService = new ProductService();

    private ReviewService reviewService = new ReviewService();

    public ProductReviewPojo getProductReview(int productId) {

        long startTime = System.currentTimeMillis();
        CompletableFuture<Product> productCompletableFuture =
                CompletableFuture.supplyAsync(() -> productService.getProduct(productId)); // non-blocking

        CompletableFuture<Review> reviewCompletableFuture =
                CompletableFuture.supplyAsync(() -> reviewService.getReviewBasedOnProductId(productId)); // non-blocking

        ProductReviewPojo productReviewPojo = productCompletableFuture.thenCombine(reviewCompletableFuture, (product, review) ->
                new ProductReviewPojo(product, review)).join();

        System.out.println("Time required to complete task = " + (System.currentTimeMillis() - startTime));

        return productReviewPojo; // blocking call to get those values



    }
}
