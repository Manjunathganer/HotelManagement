package rest;

import java.util.InputMismatchException;
import java.util.Scanner;

public class RestaurantApp {

    public static void main(String[] args) {

        MenuService menuService = new MenuService();
        CustomerService customerService = new CustomerService();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            try {
                System.out.println("\n==== Restaurant Management ====");
                System.out.println("1. Menu Management");
                System.out.println("2. Customer Management");
                System.out.println("3. Exit");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {

                    // ================= MENU MANAGEMENT =================
                    case 1:
                        System.out.println("\n1. Add Menu");
                        System.out.println("2. View Menu");
                        System.out.println("3. Update Menu Price");
                        System.out.println("4. Delete Menu");

                        int mChoice = sc.nextInt();
                        sc.nextLine();

                        switch (mChoice) {

                            case 1: // ADD MENU
                                System.out.print("Enter Menu ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter Menu Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter Price: ");
                                double price = sc.nextDouble();
                                sc.nextLine();

                                System.out.print("Enter Category: ");
                                String category = sc.nextLine();

                                menuService.addMenu(
                                        new Menu(id, name, price, category));
                                break;

                            case 2: // VIEW MENU
                                menuService.viewMenus();
                                break;

                            case 3: // UPDATE MENU
                                System.out.print("Enter Menu ID: ");
                                int updateId = sc.nextInt();

                                System.out.print("Enter New Price: ");
                                double newPrice = sc.nextDouble();

                                menuService.updateMenu(updateId, newPrice);
                                break;

                            case 4: // DELETE MENU
                                System.out.print("Enter Menu ID: ");
                                int deleteId = sc.nextInt();

                                menuService.deleteMenu(deleteId);
                                break;

                            default:
                                System.out.println("Invalid Menu Option");
                        }
                        break;

                    // ================= CUSTOMER MANAGEMENT =================
                    case 2:
                        System.out.print("Enter Customer ID: ");
                        int cid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String cname = sc.nextLine();

                        System.out.print("Enter Phone Number: ");
                        long phone = sc.nextLong();

                        customerService.addCustomer(
                                new Customer(cid, cname, phone));
                        customerService.viewCustomers();
                        break;

                    case 3:
                        exit = true;
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid selection");
                }
            }
            catch (InputMismatchException e) {
                System.out.println("❌ Invalid input type. Please enter correct value.");
                sc.nextLine(); // clear buffer
            }
            catch (DuplicateEntryException | ResourceNotFoundException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
        sc.close();
    }
}
