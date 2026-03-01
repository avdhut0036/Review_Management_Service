package org.example.pojo;

public class Review {
    private int productId;
    private double reviews;

    public Review() {

    }

    public Review(int productId, double reviews) {
        this.productId = productId;
        this.reviews = reviews;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public double getReviews() {
        return reviews;
    }

    public void setReviews(double reviews) {
        this.reviews = reviews;
    }

    @Override
    public String toString() {
        return "Review{" +
                "productId=" + productId +
                ", reviews=" + reviews +
                '}';
    }
}
