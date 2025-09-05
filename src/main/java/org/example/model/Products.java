package org.example.model;

public class Products {
    String product;
    int productid;
    int price;
    int stock;

    public Products(String product, int productid, int price, int stock) {
        this.product = product;
        this.productid = productid;
        this.price = price;
        this.stock = stock;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getProductid() {
        return productid;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }
}