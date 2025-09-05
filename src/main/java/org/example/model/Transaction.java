package org.example.model;

import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

public class Transaction<T extends Products> {
    Scanner sc = new Scanner(System.in);
    boolean flag=false;
    int membership=-1;
    String member_name;
    String member_mobile;

    public void getCart(List<Products> shoppingCart, double total,Map<Integer,Integer> mapCart) {
        Iterator<Products> cart = shoppingCart.iterator();
        while (cart.hasNext()) {
            Products data4 = cart.next();
            String[] data1 = data4.toString().split(" ");
            int productIdToModify = Integer.parseInt(data1[0]);
            String str = data1[2];
            if (productIdToModify>=1 && productIdToModify<=10000) {
                try {
                    String filePath = "dress.txt";
                    File file = new File(filePath);
                    File tempFile = new File("temp.txt");
                    FileWriter fileWriter = new FileWriter(tempFile);
                    Scanner fileReader = new Scanner(file);
                    while (fileReader.hasNextLine()) {
                        String data = fileReader.nextLine();
                        String[] data2 = data.split(" ");
                        if (data2.length >= 7) {
                            System.out.println("yes i  am in dress");
                            int existingProductId = Integer.parseInt(data2[0]);
                            if (existingProductId == productIdToModify) {
                                int productid = Integer.parseInt(data2[0]);
                                int price = Integer.parseInt(data2[1]);
                                String product = data2[2];
                                String dresstype = data2[3];
                                String brand = data2[4];
                                char size = data2[5].charAt(0);
                                int availability = Integer.parseInt(data2[6]) - mapCart.get(productid);
                                int stock = availability;
                                System.out.println(stock);
                                data = productid + " " + price + " " + product + " " + dresstype + " " + brand + " " + size + " " + stock;
                            }
                        }
                        fileWriter.write(data + "\n");
                    }
                    fileReader.close();
                    fileWriter.close();
                    if(file.delete()){
                        tempFile.renameTo(file);
                    }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else if (productIdToModify>10000 && productIdToModify<=30000) {
                try {
                    String filePath = "groceries.txt";
                    File file = new File(filePath);
                    File tempFile = new File("temp.txt");
                    FileWriter fileWriter = new FileWriter(tempFile);
                    Scanner fileReader = new Scanner(file);
                    while (fileReader.hasNextLine()) {
                        String data = fileReader.nextLine();
                        String[] data2 = data.split("\\s+", 9);
                        if (data2.length >= 9) {
                            int existingProductId = Integer.parseInt(data2[0]);
                            if (existingProductId == productIdToModify) {
                                int productid = Integer.parseInt(data2[0]);
                                int price = Integer.parseInt(data2[1]);
                                String product = data2[2];
                                String productname = data2[3];
                                String brand = data2[4];
                                String quantity = data2[5];
                                int availability = Integer.parseInt(data2[6]) - mapCart.get(productid);
                                int stock = availability;
                                String  manufactured_date=data2[7];
                                String  expired_date=data2[8];
                                data = productid + " " + price + " " + product + " " + productname + " " + brand + " " + quantity + " " + stock+ " " + manufactured_date + " " +  expired_date;
                            }
                        }
                        fileWriter.write(data + "\n");
                    }
                    fileReader.close();
                    fileWriter.close();
                    if(file.delete()){
                        tempFile.renameTo(file);
                    }
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else if (productIdToModify>30000 && productIdToModify<=50000) {
                try {
                    String filePath = "grooming.txt";
                    File file = new File(filePath);
                    File tempFile = new File("temp.txt");
                    FileWriter fileWriter = new FileWriter(tempFile, true);
                    Scanner fileReader = new Scanner(file);
                    while (fileReader.hasNextLine()) {
                        String data = fileReader.nextLine();
                        String[] data2 = data.split("\\s+", 9);
                        if (data2.length >= 9) {
                            int existingProductId = Integer.parseInt(data2[0]);
                            if (existingProductId == productIdToModify) {
                                int productid = Integer.parseInt(data2[0]);
                                int price = Integer.parseInt(data2[1]);
                                String product = data2[2];
                                String productname = data2[3];
                                String quantity = data2[4];
                                String brand = data2[5];
                                int availability = Integer.parseInt(data2[6]) - mapCart.get(productid);
                                int stock = availability;
                                String  manufactured_date=data2[7];
                                String  expired_date=data2[8];
                                data = productid + " " + price + " " + product + " " + productname + " " + brand + " " + quantity + " " + stock+ " " + manufactured_date + " " +  expired_date;
                            }
                        }
                        fileWriter.write(data + "\n");
                    }
                    fileReader.close();
                    fileWriter.close();
                    if(file.delete()){
                        tempFile.renameTo(file);
                    }
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    public void billing(List<Products> shoppingCart, double total,Map<Integer,Integer> mapCart) {
        double amount = total;
        if (total >= 2000 && total < 5000) {
            amount = total - 500;
        } else if (total >= 5000 && total < 10000) {
            amount = total - 1000;
        } else if (total > 1000) {
            amount = total - 2000;
        }

        int opt2;
        System.out.println("Already have a membershipid  press 1\nif you want to be a member press 2\notherwise press 3:");
        opt2 = sc.nextInt();
        String name="";
        String mobile="";
        if (opt2 == 1) {
            int choice;
            System.out.println("if you want to use the credit 1 otherwise 2");
            choice = sc.nextInt();
            int id;
            System.out.println("enter memebership id:");
            id = sc.nextInt();
            flag=true;
            membership=id;
            if (choice == 2) {
                double total1 = 0;
                try {
                    String filePath = "RegularCustomer.txt";
                    File file = new File(filePath);
                    File tempFile = new File("temp.txt");
                    FileWriter fileWriter = new FileWriter(tempFile);
                    Scanner fileReader = new Scanner(file);
                    while (fileReader.hasNextLine()) {
                        String data = fileReader.nextLine();
                        String[] data2 = data.split(" ");
                        int memberid = Integer.parseInt(data2[0]);
                        if (data2.length >= 4) {
                            if (memberid == id) {
                                int id1 = Integer.parseInt(data2[0]);
                                String mem_name = data2[1];
                                member_name=mem_name;
                                String mob_no = data2[2];
                                member_mobile=mob_no;
                                if (total > 100) {
                                    total1 += total / 100;
                                }
                                double credit = Double.parseDouble(data2[3]) + total1;
                                int use = 0;
                                System.out.println(id1);
                                System.out.println(mem_name);
                                System.out.println(mob_no);
                                System.out.println("Available credit:" + " " + credit);
                                System.out.println("Purchased Items:");
                                for (Products cart : shoppingCart) {
                                    System.out.println(cart);
                                }
                                System.out.println("Amount to pay:" + " " + amount);
                                data = id1 + " " + mem_name + " " + mob_no + " " + credit + " " + use;
                            }
                        }
                        fileWriter.write(data + "\n");
                    }
                    fileReader.close();
                    fileWriter.close();
                    if(file.delete()){
                        tempFile.renameTo(file);
                    }
                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice == 1) {
                double total2 = 0;
                try {
                    File file = new File("RegularCustomer.txt");
                    Scanner filereader = new Scanner(file);
                    while (filereader.hasNextLine()) {
                        String str1 = filereader.nextLine();
                        String[] str2 = str1.split(" ");
                        int id_no = Integer.parseInt(str2[0]);
                        if (id_no == id) {
                            double num = Double.parseDouble(str2[3]);
                            double discount = amount - (num * 50);
                            System.out.println("\tBILL\t");
                            System.out.println("Name: " + str2[1]);
                            System.out.println("Mobile: " + str2[2]);
                            System.out.println("Purchased items: ");
                            for (Products cart : shoppingCart) {
                                System.out.println(cart);
                            }
                            System.out.println("Total Amount:" + " " + discount);
                            System.out.println("\tThank you for Purchasing!!\t");
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }

                try {
                    String filePath = "RegularCustomer.txt";
                    File file = new File(filePath);
                    File tempFile = new File("temp.txt");
                    FileWriter fileWriter = new FileWriter(tempFile, true);
                    Scanner fileReader = new Scanner(file);
                    while (fileReader.hasNextLine()) {
                        String data = fileReader.nextLine();
                        String[] data2 = data.split(" ");
                        int memberid = Integer.parseInt(data2[0]);
                        if (data2.length >= 4) {
                            if (memberid == id) {
                                int id2 = Integer.parseInt(data2[0]);
                                String mem_name = data2[1];
                                String mob_no = data2[2];
                                if (total > 100) {
                                    total2 += total / 100;
                                }
                                double credit = total2;
                                int use = 1;
                                data = id2 + " " + mem_name + " " + mob_no + " " + credit + " " + use;
                            }
                        }
                        fileWriter.write(data + "\n");
                    }
                    fileReader.close();
                    fileWriter.close();
                    if (file.delete()) {
                        tempFile.renameTo(file);
                    }

                }
                catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
        else if (opt2 == 2) {
            int count = 0;
            try {
                File file1 = new File("RegularCustomer.txt");
                Scanner sc = new Scanner(file1);
                while (sc.hasNextLine()) {
                    count = count + 1;
                    break;
                }
                sc.close();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            int membershipid = count;
            System.out.println("Enter Name: ");
            sc.nextLine();
            name = sc.nextLine();
            System.out.println("Enter Mobile number: ");
            mobile = sc.next();
            double credit = total / 100;
            int use = 0;
            RegularCustomer rcustomer = new RegularCustomer(membershipid, name, mobile, credit, use);
            System.out.println("You added as a Regular customer!!");
            System.out.println("Name" + " " + name);
            System.out.println("Mobile" + " " + mobile);
            System.out.println("Membership ID:" + " " + membershipid);
            for (Products cart : shoppingCart) {
                System.out.println(cart);
            }
            System.out.println("Total Amount:" + " " + total);
            System.out.println("Amount to pay:" + " " + amount);
        }
        else if (opt2 == 3) {
            System.out.println("Enter Name: ");
            sc.nextLine();
            name = sc.nextLine();
            System.out.println("Enter Mobile number: ");
            mobile = sc.next();
            GuestCustomer gcustomer = new GuestCustomer(name, mobile);
            System.out.println("\tBILL\t");
            System.out.println("Name:" + name);
            System.out.println("Mobile no: " + mobile);
            System.out.println("Purchased items: ");
            for (Products cart : shoppingCart) {
                System.out.println(cart);
            }
            System.out.println("Total Amount:" + " " + total);
            System.out.println("Amount to pay:" + " " + amount);
        }
        StockManagement(shoppingCart,total,name,mobile,mapCart);
    }

    public void StockManagement(List<Products> shoppingCart, double total, String name, String mobile, Map<Integer,Integer> mapCart) {
        try {
            File file = new File("purchased.txt");
            File tempFile = new File("temp.txt");
            FileWriter filewriter = new FileWriter(tempFile);

            // Copy old content if file exists
            if (file.exists()) {
                try (Scanner fileReader = new Scanner(file)) {
                    while (fileReader.hasNextLine()) {
                        filewriter.write(fileReader.nextLine() + "\n");
                    }
                }
            }

            // Current timestamp
            Date currentDate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy MM dd HH:mm:ss");
            String formattedDate = dateFormat.format(currentDate);

            // Generate billId

            if(flag) {
                String prefix = member_name.substring(0, 3).toUpperCase();
                String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
                String billId = prefix + date;

                for (Products product : shoppingCart) {
                    String[] parts = product.toString().split(" ");
                    int productId = Integer.parseInt(parts[0]); // productId is at index 0

                    if (mapCart.containsKey(productId)) {
                        StringBuilder data1 = new StringBuilder();
                        data1.append(billId).append(" "); // bill id
                        data1.append(mapCart.get(productId)).append(" "); // quantity

                        for (String part : parts) {
                            data1.append(part).append(" ");
                        }

                        String line = data1 + formattedDate + " " + member_name + " " + member_mobile;
                        filewriter.write(line + "\n");
                    }
                }
            }
            else { // Guest customer
                String prefix = name.substring(0, 3).toUpperCase();
                String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
                String billId = prefix + date;

                for (Products product : shoppingCart) {
                    String[] parts = product.toString().split(" ");
                    int productId = Integer.parseInt(parts[0]); // productId is at index 0

                    if (mapCart.containsKey(productId)) {
                        StringBuilder data1 = new StringBuilder();
                        data1.append(billId).append(" "); // bill id
                        data1.append(mapCart.get(productId)).append(" "); // quantity

                        for (String part : parts) {
                            data1.append(part).append(" ");
                        }

                        String line = data1 + formattedDate + " " + name + " " + mobile;
                        filewriter.write(line + "\n");
                    }
                }
            }

            filewriter.close();

            // Replace old file with updated one
            if (!file.exists() || file.delete()) {
                tempFile.renameTo(file);
                System.out.println("Purchase records updated successfully!");
            } else {
                System.out.println("Could not update purchase records.");
            }

        } catch (IOException e) {
            System.out.println("Error managing stock: " + e.getMessage());
        }
    }

    public void refund() {
        int opt;
        System.out.println("Enter option 1 for Regular 2 for Guest customer:");
        opt = sc.nextInt();

        System.out.println("Enter the product id:");
        int id = sc.nextInt();

        System.out.println("Enter the bill id:");
        String billid = sc.next();

        System.out.println("Enter Quantity to refund:");
        int quan = sc.nextInt();

        if (opt == 1) {
            System.out.println("Enter membership id:");
            int memberid = sc.nextInt();
            boolean flag = false;

            try (Scanner fileread = new Scanner(new File("RegularCustomer.txt"))) {
                while (fileread.hasNextLine()) {
                    String[] cont1 = fileread.nextLine().split(" ");
                    if (Integer.parseInt(cont1[0]) == memberid) {
                        flag = true;
                        break;
                    }
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            try {
                File file2 = new File("purchased.txt");
                File tempFile = new File("temp_purchase.txt");
                FileWriter purchaseWriter = new FileWriter(tempFile);

                Scanner filereader = new Scanner(file2);
                while (filereader.hasNextLine()) {
                    String data4 = filereader.nextLine();
                    String[] parts = data4.split(" ");
                    String bid = parts[0];
                    int quanty = Integer.parseInt(parts[1]);
                    int prodId = Integer.parseInt(parts[2]);
                    int price = Integer.parseInt(parts[3]);

                    if (prodId == id && bid.equals(billid)) {
                        if (quan > quanty) {
                            System.out.println("Refund quantity exceeds Purchased Quantity");
                            purchaseWriter.write(data4 + "\n"); // keep unchanged
                        } else {
                            int ref_amount = quan * price;   // ✅ FIXED
                            restoreStock(id, quan);          // ✅ refund quantity only
                            updateRegularCustomerRefund(memberid, ref_amount);
                            int newQty = quanty - quan;
                            if (newQty == 0) {
                                continue; // remove entry if qty becomes 0
                            } else {
                                parts[1] = String.valueOf(newQty);
                                purchaseWriter.write(String.join(" ", parts) + "\n");
                            }
                        }
                    } else {
                        purchaseWriter.write(data4 + "\n"); // keep unchanged lines
                    }
                }
                filereader.close();
                purchaseWriter.close();
                file2.delete();
                tempFile.renameTo(file2);

            } catch (IOException e) {
                System.out.println("Error in refund: " + e.getMessage());
            }

        } else if (opt == 2) {
            try {
                File file2 = new File("purchased.txt");
                File tempFile = new File("temp_purchase.txt");
                FileWriter purchaseWriter = new FileWriter(tempFile);

                Scanner filereader = new Scanner(file2);
                while (filereader.hasNextLine()) {
                    String data4 = filereader.nextLine();
                    String[] parts = data4.split(" ");
                    String bid = parts[0];
                    int quanty = Integer.parseInt(parts[1]);
                    int prodId = Integer.parseInt(parts[2]);
                    int price = Integer.parseInt(parts[3]);

                    if (prodId == id && bid.equals(billid)) {
                        if (quan > quanty) {
                            System.out.println("Refund quantity exceeds Purchased Quantity");
                            purchaseWriter.write(data4 + "\n"); // keep unchanged
                        } else {
                            int ref_amount = quan * price;  // ✅ FIXED
                            restoreStock(id, quan);
                            int newQty = quanty - quan;
                            if (newQty == 0) {
                                System.out.println("Amount Refunded Successfully: " + ref_amount);
                                continue;
                            } else {
                                parts[1] = String.valueOf(newQty);
                                purchaseWriter.write(String.join(" ", parts) + "\n");
                                System.out.println("Amount Refunded Successfully: " + ref_amount);
                            }
                        }
                    } else {
                        purchaseWriter.write(data4 + "\n"); // keep unchanged lines
                    }
                }
                filereader.close();
                purchaseWriter.close();
                file2.delete();
                tempFile.renameTo(file2);

            } catch (IOException e) {
                System.out.println("Error in refund: " + e.getMessage());
            }
        }
    }

    private void restoreStock(int id, int quan) {
        String filePath;
        if (id >= 1 && id <= 10000) filePath = "dress.txt";
        else if (id > 10000 && id <= 30000) filePath = "groceries.txt";
        else filePath = "grooming.txt";

        try {
            File file = new File(filePath);
            File tempFile = new File("temp_stock.txt");
            FileWriter fileWriter = new FileWriter(tempFile);
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String data = fileReader.nextLine();
                String[] data2 = data.split(" ");
                if (Integer.parseInt(data2[0]) == id) {
                    int stock = Integer.parseInt(data2[6]) + quan;
                    data2[6] = String.valueOf(stock); // ✅ always update last column
                    data = String.join(" ", data2);
                }
                fileWriter.write(data + "\n");
            }

            fileReader.close();
            fileWriter.close();
            file.delete();
            tempFile.renameTo(file);

        } catch (IOException e) {
            System.out.println("Error restoring stock: " + e.getMessage());
        }
    }

    private void updateRegularCustomerRefund(int memberid, int amount) {
        try {
            File file = new File("RegularCustomer.txt");
            File tempFile = new File("temp_customer.txt");
            FileWriter fileWriter = new FileWriter(tempFile);
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String[] parts = fileReader.nextLine().split(" ");
                if (Integer.parseInt(parts[0]) == memberid) {
                    int creditUsage = Integer.parseInt(parts[4]);
                    double credit = Double.parseDouble(parts[3]);
                    if (creditUsage == 1) {
                        System.out.println("50% Amount will get refunded");
                        System.out.println("Amount Refunded Successfully: " + amount / 2);
                    } else {
                        if (amount > 100) {
                            credit = credit - amount / 100;   // ✅ subtract credit points
                        }
                        System.out.println("Amount Refunded Successfully: " + amount);
                    }
                    parts[3] = String.valueOf(credit);  // ✅ save updated credit back
                }
                fileWriter.write(String.join(" ", parts) + "\n");
            }
            fileReader.close();
            fileWriter.close();
            file.delete();
            tempFile.renameTo(file);

        } catch (IOException e) {
            System.out.println("Error updating regular customer refund: " + e.getMessage());
        }
    }



}