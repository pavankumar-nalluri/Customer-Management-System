package Com.Codegnan.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Com.Codegnan.ConnectionUtil.DBConnectionUtil;
import Com.Codegnan.Exceptions.InvalidCustomerException;
import Com.Codegnan.Model.Customer;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public void save(Customer customer) {
        String sql = "INSERT INTO customers (id, name, email) VALUES (?, ?, ?)";
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, customer.getId());
            pst.setString(2, customer.getName());
            pst.setString(3, customer.getEmail());
            pst.executeUpdate();
            System.out.println("Customer Saved: " + customer);
        } catch (SQLException e) {
            System.out.println("Save Failed: " + e.getMessage());
        }
    }

    @Override
    public List<Customer> findAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(new Customer(rs.getInt("id"),
                                      rs.getString("name"),
                                      rs.getString("email")));
            }

        } catch (SQLException e) {
            System.out.println("Fetch Failed: " + e.getMessage());
        }
        return list;
    }

    @Override
    public Customer findById(int id) throws InvalidCustomerException {
        String sql = "SELECT * FROM customers WHERE id = ?";
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return new Customer(rs.getInt("id"),
                                    rs.getString("name"),
                                    rs.getString("email"));
            } else {
                throw new InvalidCustomerException("Customer ID not found: " + id);
            }

        } catch (SQLException e) {
            throw new InvalidCustomerException("Database Error: " + e.getMessage());
        }
    }

    @Override
    public void update(Customer customer) throws InvalidCustomerException {
        String sql = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, customer.getName());
            pst.setString(2, customer.getEmail());
            pst.setInt(3, customer.getId());

            int rows = pst.executeUpdate();
            if (rows == 0) {
                throw new InvalidCustomerException("Customer ID not found for update: " + customer.getId());
            } else {
                System.out.println("Customer Updated: " + customer);
            }

        } catch (SQLException e) {
            System.out.println("Update Failed: " + e.getMessage());
        }
    }

    @Override
    public void deleteById(int id) throws InvalidCustomerException {
        String sql = "DELETE FROM customers WHERE id = ?";
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            if (rows == 0) {
                throw new InvalidCustomerException("Customer ID not found for deletion: " + id);
            } else {
                System.out.println("Customer Deleted (ID: " + id + ")");
            }

        } catch (SQLException e) {
            System.out.println("Delete Failed: " + e.getMessage());
        }
    }
}
