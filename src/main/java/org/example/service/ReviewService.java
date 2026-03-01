package org.example.service;

import org.example.pojo.Review;

public class ReviewService {

    public Review getReviewBasedOnProductId(int productId) {
       Review review =
               switch(productId) {
            case 1 ->
                new Review(1,4.8);
            case 2 ->
                new Review(2,4.5);
            case 3 ->
                new Review(3,2.5);
            default ->
                new Review();
        };

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return review;
    }
}
