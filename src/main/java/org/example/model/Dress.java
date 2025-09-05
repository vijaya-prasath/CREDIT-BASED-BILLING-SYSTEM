package org.example.model;

import java.util.Date;

class Dress extends Products {
    String dresstype;
    String brand;
    char size;


    public Dress(int productid, int price, String product, String dresstype, String brand, char size, int stock) {
        super(product, productid, price, stock);
        this.dresstype = dresstype;
        this.brand = brand;
        this.size = size;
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

    public String getDresstype() {
        return dresstype;
    }

    public String getBrand() {
        return brand;
    }

    public char getSize() {
        return size;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String toString() {
        return String.format("%d %d %s %s %s %c %d", getProductid(), getPrice(), getProduct(), getDresstype(), getBrand(), getSize(), getStock());
    }
}