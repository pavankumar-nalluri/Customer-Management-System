package Com.Codegnan.Service;

import java.util.List;
import Com.Codegnan.Exceptions.InvalidCustomerException;
import Com.Codegnan.Model.Customer;

public interface CustomerService {
    void addCustomer(Customer customer);
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id) throws InvalidCustomerException;
    void updateCustomer(Customer customer) throws InvalidCustomerException;
    void deleteCustomerById(int id) throws InvalidCustomerException;
}
