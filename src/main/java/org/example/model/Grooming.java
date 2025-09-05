package org.example.model;

class Grooming extends Products {
    String productname;
    String quantity;
    String brand;
    private String manufactured_date;
    private String expired_date;

    public Grooming(int productid, int price, String product, String productname, String quantity, String brand, int stock, String manufactured_date, String expired_date) {
        super(product, productid, price, stock);
        this.productname = productname;
        this.quantity = quantity;
        this.brand = brand;
        this.manufactured_date=manufactured_date;
        this.expired_date=expired_date;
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

    public String getProductname() {
        return productname;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getBrand() {
        return brand;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getManufactured_date(){
        return  manufactured_date;
    }

    public void setManufactured_date(String manufacturedDate){
        this.manufactured_date=manufacturedDate;
    }

    public String getExpired_date() {
        return expired_date;
    }

    public void setExpired_date(String expired_date) {
        this.expired_date = expired_date;
    }

    public String toString() {
        return String.format("%d %d %s %s %s %s %d %s %s", getProductid(), getPrice(), getProduct(), getProductname(), getQuantity(), getBrand(), getStock() , getManufactured_date(),getExpired_date());
    }
}
