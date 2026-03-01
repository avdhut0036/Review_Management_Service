package org.example.pojo;

public class ProductReviewPojo {

    private Product product;

    private Review review;

    public ProductReviewPojo(Product product, Review review) {
        this.product = product;
        this.review = review;
    }

    public ProductReviewPojo() {
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Review getReview() {
        return review;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    @Override
    public String toString() {
        return "ProductReviewPojo{" +
                "product=" + product +
                ", review=" + review +
                '}';
    }
}
