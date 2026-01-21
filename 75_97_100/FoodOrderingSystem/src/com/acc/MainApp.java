package com.acc;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- FOOD ORDERING SYSTEM ----");
            System.out.println("1. Add Food");
            System.out.println("2. View Food");
            System.out.println("3. Update Food Price");
            System.out.println("4. Delete Food");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Food ID: ");
                        int id = sc.nextInt();

                        System.out.print("Food Name: ");
                        String name = sc.next();

                        System.out.print("Price: ");
                        int price = sc.nextInt();   // ✅ INT

                        FoodDAO.addFood(id, name, price);
                        break;

                    case 2:
                        FoodDAO.viewFood();
                        break;

                    case 3:
                        System.out.print("Food ID: ");
                        int fid = sc.nextInt();

                        System.out.print("New Price: ");
                        int newPrice = sc.nextInt(); // ✅ INT

                        FoodDAO.updateFoodPrice(fid, newPrice);
                        break;

                    case 4:
                        System.out.print("Food ID: ");
                        int delId = sc.nextInt();

                        FoodDAO.deleteFood(delId);
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); 
            }
        }
    }
}