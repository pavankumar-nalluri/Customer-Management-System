package Com.Codegnan.dao;

import java.util.List;
import Com.Codegnan.Exceptions.InvalidCustomerException;
import Com.Codegnan.Model.Customer;

public interface CustomerDAO {
    void save(Customer customer);
    List<Customer> findAll();
    Customer findById(int id) throws InvalidCustomerException;
    void update(Customer customer) throws InvalidCustomerException;
    void deleteById(int id) throws InvalidCustomerException;
}
