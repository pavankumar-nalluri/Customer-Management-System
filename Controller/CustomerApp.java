package Com.Codegnan.Controller;

import java.sql.*;
import java.util.Scanner;

public class CustomerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jfs_30", "root", "root");

            while (true) {
                System.out.println("\n===== CUSTOMER MENU =====");
                System.out.println("1. Insert Customer");
                System.out.println("2. Update Customer Email");
                System.out.println("3. Delete Customer");
                System.out.println("4. Display All Customers");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        // INSERT
                        String insertSql = "INSERT INTO CUSTOMER (CUSTOMERID, FIRSTNAME, LASTNAME, EMAIL) VALUES (?, ?, ?, ?)";
                        PreparedStatement psInsert = con.prepareStatement(insertSql);

                        System.out.print("Enter Customer ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter First Name: ");
                        String fname = sc.nextLine();
                        System.out.print("Enter Last Name: ");
                        String lname = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        psInsert.setInt(1, id);
                        psInsert.setString(2, fname);
                        psInsert.setString(3, lname);
                        psInsert.setString(4, email);

                        int rows = psInsert.executeUpdate();
                        System.out.println(rows > 0 ? "Customer inserted successfully!" : "Insert failed.");
                        psInsert.close();
                        break;

                    case 2:
                        // UPDATE
                        String updateSql = "UPDATE CUSTOMER SET EMAIL=? WHERE CUSTOMERID=?";
                        PreparedStatement psUpdate = con.prepareStatement(updateSql);

                        System.out.print("Enter Customer ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new Email: ");
                        String newEmail = sc.nextLine();

                        psUpdate.setString(1, newEmail);
                        psUpdate.setInt(2, updateId);

                        int updated = psUpdate.executeUpdate();
                        System.out.println(updated > 0 ? "Email updated!" : "No such customer found.");
                        psUpdate.close();
                        break;

                    case 3:
                        // DELETE
                        String deleteSql = "DELETE FROM CUSTOMER WHERE CUSTOMERID=?";
                        PreparedStatement psDelete = con.prepareStatement(deleteSql);

                        System.out.print("Enter Customer ID to delete: ");
                        int deleteId = sc.nextInt();

                        psDelete.setInt(1, deleteId);
                        int deleted = psDelete.executeUpdate();
                        System.out.println(deleted > 0 ? "Customer deleted!" : "No such customer found.");
                        psDelete.close();
                        break;

                    case 4:
                        // DISPLAY
                        String selectSql = "SELECT * FROM CUSTOMER";
                        PreparedStatement psSelect = con.prepareStatement(selectSql);
                        ResultSet rs = psSelect.executeQuery();

                        System.out.println("\n--- Customer Records ---");
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("CUSTOMERID") +
                                    ", Name: " + rs.getString("FIRSTNAME") + " " + rs.getString("LASTNAME") +
                                    ", Email: " + rs.getString("EMAIL"));
                        }
                        psSelect.close();
                        break;

                    case 5:
                        System.out.println("Exiting program. Goodbye!");
                        con.close();
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
