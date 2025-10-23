package Com.Codegnan.Service;

import java.util.List;
import Com.Codegnan.Exceptions.InvalidCustomerException;
import Com.Codegnan.Model.Customer;
import Com.Codegnan.dao.CustomerDAO;
import Com.Codegnan.dao.CustomerDAOImpl;

public class CustomerServiceImpl implements CustomerService {

    CustomerDAO dao = new CustomerDAOImpl();

    @Override
    public void addCustomer(Customer customer) {
        dao.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return dao.findAll();
    }

    @Override
    public Customer getCustomerById(int id) throws InvalidCustomerException {
        return dao.findById(id);
    }

    @Override
    public void updateCustomer(Customer customer) throws InvalidCustomerException {
        dao.update(customer);
    }

    @Override
    public void deleteCustomerById(int id) throws InvalidCustomerException {
        dao.deleteById(id);
    }
}
