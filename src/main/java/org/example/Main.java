package org.example;

import org.example.model.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) throws MembershipIdException {
        int choice;
        Scanner sc = new Scanner(System.in);
        System.out.println("\tCREDIT-BASED BILLING SYSTEM\t");
        System.out.print("Enter in as\n1.Customer\n2.Admin\n");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        if(choice == 1){
            int type2;
            System.out.println("Entered in as CUSTOMER!!");
            System.out.print("Are you a Regular Customer? Yes(1)/No(0)/Refund(2): ");
            type2 = sc.nextInt();

            if(type2 == 0){
                GuestCustomer gcustomer = new GuestCustomer(" ", " ");
                gcustomer.makePurchase();
            }
            else if (type2 == 1) {
                int membershipid;
                System.out.print("Enter Membership ID: ");
                membershipid = sc.nextInt();

                try {
                    File file = new File("RegularCustomer.txt");
                    Scanner filereader = new Scanner(file);
                    boolean foundMember = false;

                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] parts = data.split(" ");
                        if (parts.length >=4) {
                            try {
                                System.out.println("yes");
                                int id = Integer.parseInt(parts[0]);
                                if (id == membershipid) {
                                    System.out.println("yes");
                                    RegularCustomer rcustomer = new RegularCustomer(membershipid);
                                    filereader.close();
                                    rcustomer.makePurchase();
                                    foundMember = true;
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                // Skip invalid lines in the file
                                continue;
                            }
                        }
                    }

                    // If no matching membership ID was found after checking all lines
                    if (!foundMember) {
                        throw new MembershipIdException("Invalid membership ID: " + membershipid);
                    }

                } catch (MembershipIdException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            else if(type2 == 2){
                Transaction<Products> transaction1 = new Transaction<>();
                transaction1.refund();
            }
            else {
                System.out.println("Invalid choice. Please select 0, 1, or 2.");
            }
        }
        else if(choice == 2){
            String username;
            System.out.print("Enter username: ");
            username = sc.next();
            String password;
            System.out.print("Enter password: ");
            password = sc.next();

            if (password.equals("5689") && username.equalsIgnoreCase("credits")) {
                Admin admin = new Admin(username, password);
                admin.checkLowNotification();
                admin.managingStocks();
            }
            else{
                System.out.println("Invalid username or password.");
            }
        }
        else {
            System.out.println("Invalid choice. Please select 1 or 2.");
        }

        sc.close();
    }
}
