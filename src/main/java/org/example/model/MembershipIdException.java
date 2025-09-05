package org.example.model;

public class MembershipIdException extends Exception {
    String message;

    public MembershipIdException(String message) {
        this.message = message;
    }

    public String toString() {
        return message;
    }
}

class ProductIdException extends Exception {
    String message;

    public ProductIdException(String message) {
        this.message = message;
    }

    public String toString() {
        return message;
    }
}