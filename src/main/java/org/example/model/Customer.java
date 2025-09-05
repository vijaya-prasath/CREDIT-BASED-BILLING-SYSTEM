package org.example.model;

import java.io.*;
import java.util.*;

abstract class Customer<T extends Products> {
    String name;
    String mobileno;
    List<Products> shoppingCart = new ArrayList<>();
    HashMap<Integer,Integer> mapCart=new HashMap<>();
    double total = 0.0;
    Scanner sc = new Scanner(System.in);

    public void makePurchase() {
        int choice;
        while(true) {
            String product;
            System.out.println("Enter product type to view (dress/grocery/grooming) otherwise 0 ");
            product = sc.next();

            if (product.equals("dress")) {
                try {
                    File file = new File("dress.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] data1 = data.split(" ");
                        if (data1.length >= 7) {
                            System.out.println(data1[0] + " " + data1[1] + " " + data1[2] + " " +
                                    data1[3] + " " + data1[4] + " " + data1[5] + "\n");
                        }
                    }
                    filereader.close();
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else if (product.equals("grocery")) {
                try {
                    File file = new File("groceries.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] data1 = data.split(" ");
                        if (data1.length >= 9) {
                            System.out.println(data1[0] + " " + data1[1] + " " + data1[2] + " " +
                                    data1[3] + " " + data1[4] + " " + data1[5]);
                        }
                    }
                    filereader.close();
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else if (product.equals("grooming")) {
                try {
                    File file = new File("grooming.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] data1 = data.split(" ");
                        if (data1.length >= 9) {
                            System.out.println(data1[0] + " " + data1[1] + " " + data1[2] + " " +
                                    data1[3] + " " + data1[4] + " " + data1[5]);
                        }
                    }
                    filereader.close();
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else if(product.equals("0")) {
                break;
            }
        }

        System.out.println("enter 1 to shop else 0:");
        choice = sc.nextInt();
        if(choice == 1) {
            addToCart();
        }
    }

    public void addToCart() {
        int shop = 1;
        while(shop == 1) {
            String product;
            System.out.println("enter product type (dress/grocery/grooming):");
            product = sc.next();
            int id;
            System.out.println("enter the product id:");
            id = sc.nextInt();
            int quantity;
            System.out.println("Enter  No.Of.Items to buy:");
            quantity=sc.nextInt();
            mapCart.put(id,quantity);

            boolean found = false;

            if (product.equals("dress")) {
                try {
                    File file = new File("dress.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] data1 = data.split(" ");
                        try {
                            int data2 = Integer.parseInt(data1[0]);
                            if (data2 == id) {
                                total += Integer.parseInt(data1[1]) * quantity;
                                Dress dress = new Dress(Integer.parseInt(data1[0]), Integer.parseInt(data1[1]),
                                        data1[2], data1[3], data1[4], data1[5].charAt(0), Integer.parseInt(data1[6]));
                                shoppingCart.add(dress);
                                System.out.println(data1[2]);
                                System.out.println(shoppingCart);
                                found = true;
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number format: " + e.getMessage());
                        }
                    }
                    filereader.close();
                    if (!found) {
                        throw new ProductIdException("Invalid product id.");
                    }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                } catch (ProductIdException e) {
                    System.out.println(e.toString());
                }
            }
            else if (product.equals("grocery")) {
                try {
                    File file = new File("groceries.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] data1 = data.split("\\s+", 9);
                        int data2 = Integer.parseInt(data1[0]);
                        if (data2 == id) {
                            total += Integer.parseInt(data1[1]) * quantity;
                            Grocery groceries = new Grocery(Integer.parseInt(data1[0]), Integer.parseInt(data1[1]),
                                    data1[2], data1[3], data1[4], data1[5], Integer.parseInt(data1[6]),data1[7],data1[8]);
                            shoppingCart.add(groceries);
                            System.out.println(shoppingCart);
                            break;
                        }
                    }
                    filereader.close();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else if (product.equals("grooming")) {
                try {
                    System.out.println("in grroming");
                    File file = new File("grooming.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String data = filereader.nextLine();
                        String[] data1 = data.split("\\s+", 9);
                        int data2 = Integer.parseInt(data1[0]);
                        if (data2 == id) {
                            total += Integer.parseInt(data1[1]) * quantity;
                            Grooming grooming = new Grooming(Integer.parseInt(data1[0]), Integer.parseInt(data1[1]),
                                    data1[2], data1[3], data1[4], data1[5], Integer.parseInt(data1[6]),data1[7],data1[8]);
                            shoppingCart.add(grooming);
                            System.out.println(shoppingCart);
                            break;
                        }
                    }
                    filereader.close();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }

            System.out.print("enter 1 to continue shopping 2 to stop:");
            shop = sc.nextInt();
        }

        System.out.println(total);
        int choice;
        System.out.println("Do you you want to remove products from your cart press 1 otherwise if you are going for billing press 2:");
        choice = sc.nextInt();
        if(choice == 1) {
            removeFromCart();
        }
        else if(choice == 2) {
            getShoppingCart();
        }
    }

    public void removeFromCart() {
        while(true) {
            int id;
            System.out.print("Enter a product id otherwise 0 to stop: ");
            id = sc.nextInt();
            if(id == 0) break; // ✅ exit early if user enters 0

            int quantity;
            System.out.println("Enter Quantity to remove:");
            quantity=sc.nextInt();

            for(int ids: mapCart.keySet()){
                if(ids==id){
                    mapCart.put(ids, mapCart.get(ids)-quantity);
                    if(mapCart.get(ids) <= 0){ // ✅ fix condition
                        mapCart.remove(ids);
                    }
                }
            }

            Iterator<Products> iterator = shoppingCart.iterator();
            while (iterator.hasNext()) {
                Products cartItem = iterator.next();
                String[] data1 = cartItem.toString().split(" ");
                int data2 = Integer.parseInt(data1[0]);
                if (data2 == id) {
                    total = total - (Integer.parseInt(data1[1]) * quantity);
                }
                if(!mapCart.containsKey(Integer.parseInt(data1[0]))){
                    iterator.remove();
                    break;
                }
            }
        }
        System.out.println(total);
        System.out.println(shoppingCart);
        getShoppingCart();
    }

    public void getShoppingCart() {
        System.out.println(shoppingCart);
        System.out.println(total);
        Transaction<Products> transaction = new Transaction<>();
        transaction.getCart(shoppingCart, total,mapCart);
        transaction.billing(shoppingCart, total,mapCart);
    }
}
