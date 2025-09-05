package org.example.model;

class Grocery extends Products {
    private String productname;
    private String quantity;
    private String brand;
    private String manufactured_date;
    private String expired_date;

    public Grocery(int productid, int price, String product, String productname,
                   String brand, String quantity, int stock,String manufactured_date,String expired_date) {
        super(product, productid, price, stock);
        this.brand = brand;
        this.productname = productname;
        this.quantity = quantity;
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

    public String getProductname() {
        return productname;
    }

    public String getBrand() {
        return brand;
    }

    public String getQuantity() {
        return quantity;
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

    public String getManufactured_date(){
        return manufactured_date;
    }

    public void setManufactured_date(String manufactured_date) {
        this.manufactured_date = manufactured_date;
    }

    public String getExpired_date() {
        return expired_date;
    }

    public void setExpired_date(String expired_date) {
        this.expired_date = expired_date;
    }

    @Override
    public String toString() {
        return String.format("%d %d %s %s %s %s %d %s %s",
                getProductid(), getPrice(), getProduct(),
                getProductname(), getBrand(), getQuantity(), getStock(),getManufactured_date(),getExpired_date());
    }
}