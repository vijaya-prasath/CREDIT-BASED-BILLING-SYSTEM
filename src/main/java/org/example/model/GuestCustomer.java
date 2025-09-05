package org.example.model;

import java.io.*;
import java.util.*;

public class GuestCustomer extends Customer<Products> {
    Scanner sc = new Scanner(System.in);

    public GuestCustomer(String name, String mobileno) {
        this.name = name;
        this.mobileno = mobileno;

        try {
            FileWriter fileWriter = new FileWriter("GuestCustomer.txt", true);
            fileWriter.write(name + " " + mobileno + "\n");
            fileWriter.close();
            System.out.println("Data written to file successfully.");
        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}