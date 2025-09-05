package org.example.model;
import java.io.*;
import java.util.*;

public class RegularCustomer extends Customer<Products> {
    Scanner sc = new Scanner(System.in);
    double credit;
    int membershipid;
    int use;

    public RegularCustomer(int membershipid) {
        this.membershipid = membershipid;
    }

    public RegularCustomer(int membershipid, String name, String mobileno, double credit, int use) {
        this.name = name;
        this.mobileno = mobileno;
        this.membershipid = membershipid;
        this.credit = credit;
        this.use = use;

        try {
            FileWriter fileWriter = new FileWriter("RegularCustomer.txt", true);
            fileWriter.write(membershipid + " " + name + " " + mobileno + " " + credit + " " + use + "\n");
            fileWriter.close();
            System.out.println("Data written to file successfully.");
        }
        catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}