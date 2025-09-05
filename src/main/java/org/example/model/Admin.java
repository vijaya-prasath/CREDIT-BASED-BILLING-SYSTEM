package org.example.model;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Admin {
    String adminname;
    String password;
    Scanner sc = new Scanner(System.in);

    public Admin(String adminname, String password) {
        this.adminname = adminname;
        this.password = password;
    }

    public String getAdminname() {
        return adminname;
    }

    public String getPassword() {
        return password;
    }

    public void managingStocks() {
        while (true) {
            System.out.println("\tSTOCKS\t\n");
            System.out.println("\nEnter 1 to add products\n2 to update products\n 3 for view revenue\n-1 to stop");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline after nextInt()
            if (choice == -1) {
                break;
            }
            if (choice == 1) {
                addStocks();
            } else if (choice == 2) {
                updateStocks();
            } else if (choice == 3) {
                Revenue();
            }
        }
    }

    public void addStocks() {
        String data;
        while (true) {
            System.out.print("Enter product type to add(dress/grocery/grooming)\nto stop enter -1:");
            data = sc.nextLine();
            if (data.equalsIgnoreCase("-1")) {
                break;
            }
            if (data.equals("dress")) {
                FileWriter fileupdate = null;

                System.out.println("Enter product name:");
                String product = sc.nextLine();

                System.out.println("Enter the product id:");
                String product_id = sc.nextLine();

                System.out.println("Enter the product price:");
                String price = sc.nextLine();

                System.out.println("Enter the product specification:");
                String specification = sc.nextLine();

                System.out.println("Enter the product's brand:");
                String brand = sc.nextLine();

                System.out.println("Enter the size:");
                String size = sc.nextLine();

                System.out.println("Enter the no of items:");
                String no_of_items = sc.nextLine();
                try {
                    fileupdate = new FileWriter("dress.txt", true);
                    String str = product_id + " " + price + " " + product + " " + specification + " " + brand + " " + size + " " + no_of_items + "\n";
                    fileupdate.write(str);
                    System.out.println("Dress product added successfully!");
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                } finally {
                    if (fileupdate != null) {
                        try {
                            fileupdate.close();
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
            }
            else if (data.equals("grocery")) {
                System.out.println("Enter the product id:");
                String product_id = sc.nextLine();

                System.out.println("Enter product name:");
                String product = sc.nextLine();

                System.out.println("Enter the product price per item:");
                String price = sc.nextLine();

                System.out.println("Enter the product specification:");
                String specification = sc.nextLine();

                System.out.println("Enter the product's brand:");
                String brand = sc.nextLine();

                System.out.println("Enter the product quantity:");
                String quantity = sc.nextLine();

                System.out.println("Enter the no of items:");
                String no_of_items = sc.nextLine();

                System.out.println("Enter Manufactured Date (dd/MM/yyyy):");
                String manuf_date = sc.nextLine();

                System.out.println("Enter Expired Date (dd/MM/yyyy):");
                String exp_date = sc.nextLine();

                Date manufactured_date = null;
                Date expired_date = null;
                try {
                    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
                    manufactured_date = formatter.parse(manuf_date);
                    expired_date = formatter.parse(exp_date);
                } catch (ParseException e) {
                    System.out.println("Invalid date format. Please use dd/MM/yyyy format.");
                    continue; // Skip this iteration and ask for input again
                }

                FileWriter fileupdate = null;
                try {
                    fileupdate = new FileWriter("groceries.txt", true);
                    String str = product_id + " " + price + " " + product + " " + specification + " " + brand + " " + quantity + " " + no_of_items + " " + manufactured_date + " " + expired_date + "\n";
                    fileupdate.write(str);
                    System.out.println("Grocery product added successfully!");
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                } finally {
                    if (fileupdate != null) {
                        try {
                            fileupdate.close();
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
            }
            else if (data.equals("grooming")) {
                System.out.println("Enter the product id:");
                String product_id = sc.nextLine();

                System.out.println("Enter product name:");
                String product = sc.nextLine();

                System.out.println("Enter the product price per item:");
                String price = sc.nextLine();

                System.out.println("Enter the product specification:");
                String specification = sc.nextLine();

                System.out.println("Enter the Product's Brand:");
                String brand = sc.nextLine();

                System.out.println("Enter the product quantity:");
                String quantity = sc.nextLine();

                System.out.println("Enter the no of items:");
                String no_of_items = sc.nextLine();

                System.out.println("Enter Manufactured Date (dd/MM/yyyy):");
                String manuf_date = sc.nextLine();

                System.out.println("Enter Expired Date (dd/MM/yyyy):");
                String exp_date = sc.nextLine();

                Date manufactured_date = null;
                Date expired_date = null;
                try {
                    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
                    manufactured_date = formatter.parse(manuf_date);
                    expired_date = formatter.parse(exp_date);
                } catch (ParseException e) {
                    System.out.println("Invalid date format. Please use dd/MM/yyyy format.");
                    continue; // Skip this iteration and ask for input again
                }

                FileWriter fileupdate = null;
                try {
                    fileupdate = new FileWriter("grooming.txt", true);
                    String str = product_id + " " + price + " " + product + " " + specification + " " + brand + " " + quantity + " " + no_of_items + " " + manufactured_date + " " + expired_date + "\n";
                    fileupdate.write(str);
                    System.out.println("Grooming product added successfully!");
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                } finally {
                    if (fileupdate != null) {
                        try {
                            fileupdate.close();
                        } catch (IOException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
            } else {
                System.out.println("Invalid category");
            }
        }
    }

    public void updateStocks() {
        String product_name;
        while (true) {
            System.out.println("enter the product type(dress/grocery/grooming)\nto stop enter -1:");
            product_name = sc.nextLine();
            if (product_name.equalsIgnoreCase("-1")) {
                break;
            }
            else if (product_name.equalsIgnoreCase("dress")) {
                int id;
                System.out.println("enter product id:");
                id = sc.nextInt();
                int flag;
                System.out.println("Choose a choice 1 to update price 2 to update stock:");
                flag = sc.nextInt();
                sc.nextLine(); // Consume newline after nextInt()
                int new_price;
                int increament;
                if (flag == 1) {
                    System.out.println("enter price to update");
                    new_price = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    try {
                        String filePath = "dress.txt";
                        File file = new File(filePath);
                        File tempFile = new File("temp.txt");
                        FileWriter fileWriter = new FileWriter(tempFile, false); // Changed to false to overwrite
                        Scanner fileReader = new Scanner(file);
                        boolean found = false;
                        while (fileReader.hasNextLine()) {
                            String data = fileReader.nextLine();
                            String[] data2 = data.split(" ");
                            if (data2.length >= 7) {
                                int existingProductId = Integer.parseInt(data2[0]);
                                if (existingProductId == id) {
                                    found = true;
                                    int productid = Integer.parseInt(data2[0]);
                                    int price = new_price;
                                    String product = data2[2];
                                    String dresstype = data2[3];
                                    String brand = data2[4];
                                    String size = data2[5];
                                    int stock = Integer.parseInt(data2[6]);
                                    data = productid + " " + price + " " + product + " " + dresstype + " " + brand + " " + size + " " + stock;
                                }
                            }
                            fileWriter.write(data + "\n");
                        }
                        fileReader.close();
                        fileWriter.close();
                        if (file.delete()) {
                            tempFile.renameTo(file);
                            if (found) {
                                System.out.println("Price updated successfully!");
                            } else {
                                System.out.println("Product ID not found!");
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in file!");
                    }
                }

                if (flag == 2) {
                    System.out.println("enter the stock to update:");
                    increament = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    try {
                        String filePath = "dress.txt";
                        File file = new File(filePath);
                        File tempFile = new File("temp.txt");
                        FileWriter fileWriter = new FileWriter(tempFile, false); // Changed to false to overwrite
                        Scanner fileReader = new Scanner(file);
                        boolean found = false;
                        while (fileReader.hasNextLine()) {
                            String data = fileReader.nextLine();
                            String[] data2 = data.split(" ");
                            if (data2.length >= 7) {
                                int existingProductId = Integer.parseInt(data2[0]);
                                if (existingProductId == id) {
                                    found = true;
                                    int productid = Integer.parseInt(data2[0]);
                                    int price = Integer.parseInt(data2[1]);
                                    String product = data2[2];
                                    String dresstype = data2[3];
                                    String brand = data2[4];
                                    String size = data2[5];
                                    int availability = Integer.parseInt(data2[6]) + increament;
                                    int stock = availability;
                                    data = productid + " " + price + " " + product + " " + dresstype + " " + brand + " " + size + " " + stock;
                                }
                            }
                            fileWriter.write(data + "\n");
                        }
                        fileReader.close();
                        fileWriter.close();
                        if (file.delete()) {
                            tempFile.renameTo(file);
                            if (found) {
                                System.out.println("Stock updated successfully!");
                            } else {
                                System.out.println("Product ID not found!");
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in file!");
                    }
                }
            }
            else if (product_name.equals("grocery")) {
                int id;
                System.out.println("enter product id:");
                id = sc.nextInt();
                int flag;
                System.out.println("Choose a choice 1 to update price 2 to update stock:");
                flag = sc.nextInt();
                sc.nextLine(); // Consume newline
                int new_price;
                int increament;
                if (flag == 1) {
                    System.out.println("Enter Price to Update");
                    new_price = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    try {
                        String filePath = "groceries.txt";
                        File file = new File(filePath);
                        File tempFile = new File("temp.txt");
                        FileWriter fileWriter = new FileWriter(tempFile, false); // Changed to false to overwrite
                        Scanner fileReader = new Scanner(file);
                        boolean found = false;
                        while (fileReader.hasNextLine()) {
                            String data = fileReader.nextLine();
                            String[] data2 = data.split(" ");
                            if (data2.length >= 9) { // Fixed array length check
                                int existingProductId = Integer.parseInt(data2[0]);
                                if (existingProductId == id) {
                                    found = true;
                                    int productid = Integer.parseInt(data2[0]);
                                    int price = new_price;
                                    String product = data2[2];
                                    String productname = data2[3];
                                    String brand = data2[4];
                                    String quantity = data2[5];
                                    int stock = Integer.parseInt(data2[6]);
                                    String manufactured_date = data2[7];
                                    String expired_date = data2[8];
                                    data = productid + " " + price + " " + product + " " + productname + " " + brand + " " + quantity + " " + stock + " " + manufactured_date + " " + expired_date;
                                }
                            }
                            fileWriter.write(data + "\n");
                        }
                        fileReader.close();
                        fileWriter.close();
                        if (file.delete()) {
                            tempFile.renameTo(file);
                            if (found) {
                                System.out.println("Price updated successfully!");
                            } else {
                                System.out.println("Product ID not found!");
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in file!");
                    }
                }
                else if (flag == 2) {
                    System.out.println("enter the stock to update:");
                    increament = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    try {
                        String filePath = "groceries.txt";
                        File file = new File(filePath);
                        File tempFile = new File("temp.txt");
                        FileWriter fileWriter = new FileWriter(tempFile, false); // Changed to false to overwrite
                        Scanner fileReader = new Scanner(file);
                        boolean found = false;
                        while (fileReader.hasNextLine()) {
                            String data = fileReader.nextLine();
                            String[] data2 = data.split(" ");
                            if (data2.length >= 9) { // Fixed array length check
                                int existingProductId = Integer.parseInt(data2[0]);
                                if (existingProductId == id) {
                                    found = true;
                                    int productid = Integer.parseInt(data2[0]);
                                    int price = Integer.parseInt(data2[1]);
                                    String product = data2[2];
                                    String productname = data2[3];
                                    String brand = data2[4];
                                    String quantity = data2[5];
                                    int availability = Integer.parseInt(data2[6]) + increament;
                                    int stock = availability;
                                    String manufactured_date = data2[7];
                                    String expired_date = data2[8];
                                    data = productid + " " + price + " " + product + " " + productname + " " + brand + " " + quantity + " " + stock + " " + manufactured_date + " " + expired_date;
                                }
                            }
                            fileWriter.write(data + "\n");
                        }
                        fileReader.close();
                        fileWriter.close();
                        if (file.delete()) {
                            tempFile.renameTo(file);
                            if (found) {
                                System.out.println("Stock updated successfully!");
                            } else {
                                System.out.println("Product ID not found!");
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in file!");
                    }
                }
            }
            else if (product_name.equals("grooming")) {
                int id;
                System.out.println("enter product id:");
                id = sc.nextInt();
                int flag;
                System.out.println("Choose a choice 1 to update price 2 to update stock:");
                flag = sc.nextInt();
                sc.nextLine(); // Consume newline
                int new_price;
                int increament;
                if (flag == 1) {
                    System.out.println("Enter Price to Update");
                    new_price = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    try {
                        String filePath = "grooming.txt";
                        File file = new File(filePath);
                        File tempFile = new File("temp.txt");
                        FileWriter fileWriter = new FileWriter(tempFile, false); // Changed to false to overwrite
                        Scanner fileReader = new Scanner(file);
                        boolean found = false;
                        while (fileReader.hasNextLine()) {
                            String data = fileReader.nextLine();
                            String[] data2 = data.split(" ");
                            if (data2.length >= 9) { // Fixed array length check
                                int existingProductId = Integer.parseInt(data2[0]);
                                if (existingProductId == id) {
                                    found = true;
                                    int productid = Integer.parseInt(data2[0]);
                                    int price = new_price;
                                    String product = data2[2];
                                    String productname = data2[3];
                                    String brand = data2[4];
                                    String quantity = data2[5];
                                    int stock = Integer.parseInt(data2[6]);
                                    String manufactured_date = data2[7];
                                    String expired_date = data2[8];
                                    data = productid + " " + price + " " + product + " " + productname + " " + brand + " " + quantity + " " + stock + " " + manufactured_date + " " + expired_date;
                                }
                            }
                            fileWriter.write(data + "\n");
                        }
                        fileReader.close();
                        fileWriter.close();
                        if (file.delete()) {
                            tempFile.renameTo(file);
                            if (found) {
                                System.out.println("Price updated successfully!");
                            } else {
                                System.out.println("Product ID not found!");
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in file!");
                    }
                }
                else if (flag == 2) {
                    System.out.println("Enter the stock to update:");
                    increament = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    try {
                        String filePath = "grooming.txt";
                        File file = new File(filePath);
                        File tempFile = new File("temp.txt");
                        FileWriter fileWriter = new FileWriter(tempFile, false); // Changed to false to overwrite
                        Scanner fileReader = new Scanner(file);
                        boolean found = false;
                        while (fileReader.hasNextLine()) {
                            String data = fileReader.nextLine();
                            String[] data2 = data.split(" ");
                            if (data2.length >= 9) { // Fixed array length check
                                int existingProductId = Integer.parseInt(data2[0]);
                                if (existingProductId == id) {
                                    found = true;
                                    int productid = Integer.parseInt(data2[0]);
                                    int price = Integer.parseInt(data2[1]);
                                    String product = data2[2];
                                    String productname = data2[3];
                                    String brand = data2[4];
                                    String quantity = data2[5];
                                    int availability = Integer.parseInt(data2[6]);
                                    int stock = availability + increament;
                                    String manufactured_date = data2[7];
                                    String expired_date = data2[8];
                                    data = productid + " " + price + " " + product + " " + productname + " " + brand + " " + quantity + " " + stock + " " + manufactured_date + " " + expired_date;
                                }
                            }
                            fileWriter.write(data + "\n");
                        }
                        fileReader.close();
                        fileWriter.close();
                        if (file.delete()) {
                            tempFile.renameTo(file);
                            if (found) {
                                System.out.println("Stock updated successfully!");
                            } else {
                                System.out.println("Product ID not found!");
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in file!");
                    }
                }
            } else {
                System.out.println("Invalid product type!");
            }
        }
    }

    public void Revenue() {
        int opt;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter the revenue (1 for year, 2 for month)\nto stop -1: ");
            opt = scanner.nextInt();
            if (opt == -1) {
                break;
            }
            if (opt == 1) {
                int year;
                System.out.print("Enter year: ");
                year = scanner.nextInt();
                display_revenue(year);
            }

            if (opt == 2) {
                int year, month;
                System.out.print("Enter year: ");
                year = scanner.nextInt();
                System.out.print("Enter month: ");
                month = scanner.nextInt();
                display_revenue(year, month);
            }
        }
        scanner.close(); // Moved outside the while loop
    }

    public void display_revenue(int year, int month) {
        try {
            File file = new File("purchased.txt");
            if (!file.exists()) {
                System.out.println("No purchase records found.");
                return;
            }
            Scanner sc = new Scanner(file);
            int amount = 0;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(" ");

                if (parts.length >= 9) {
                    try {
                        int num = Integer.parseInt(parts[7]);
                        int num2 = Integer.parseInt(parts[8]);
                        int price = Integer.parseInt(parts[1]);
                        if (num == year && num2 == month) {
                            amount += price;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid data format in purchased.txt");
                    }
                }
            }
            sc.close();
            System.out.println("Total Revenue for " + month + "/" + year + ": " + amount);
        } catch (IOException e) {
            System.out.println("Error reading purchased.txt: " + e.getMessage());
        }
    }

    public void display_revenue(int year) {
        try {
            File file = new File("purchased.txt");
            if (!file.exists()) {
                System.out.println("No purchase records found.");
                return;
            }
            Scanner sc = new Scanner(file);
            int amount = 0;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(" ");
                if (parts.length >= 8) {
                    try {
                        int num = Integer.parseInt(parts[7]);
                        int price = Integer.parseInt(parts[1]);
                        if (num == year) {
                            amount += price;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid data format in purchased.txt");
                    }
                }
            }
            sc.close();
            System.out.println("Total Revenue for " + year + ": " + amount);
        } catch (IOException e) {
            System.out.println("Error reading purchased.txt: " + e.getMessage());
        }
    }

    public void checkLowNotification() {
        System.out.println("Notification: Checking for low stock...");

        // Read stock information from files (e.g., dress.txt, groceries.txt, grooming.txt)
        List<String> stockFiles = List.of("dress.txt", "groceries.txt", "grooming.txt");

        for (String stockFile : stockFiles) {
            try {
                File file = new File(stockFile);

                // Check if the file exists before trying to read
                if (!file.exists()) {
                    System.out.println("File not found: " + stockFile);
                    continue;
                }

                Scanner scanner = new Scanner(file);

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] data = line.split(" ");

                    if (data.length >= 7) {
                        try {
                            int stock = Integer.parseInt(data[6]);

                            // Check if stock is below a threshold (e.g., 10)
                            if (stock < 10) {
                                System.out.println("Low stock alert for product: " + data[2] + " (Stock: " + stock + ")");
                                // Implement notification mechanism (email, SMS, in-app notification)
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid stock data for product in " + stockFile);
                        }
                    }
                }

                scanner.close();
            } catch (IOException e) {
                System.out.println("Error reading stock file: " + e.getMessage());
            }
        }
    }
}