package lk.ijse.posbackend.service;

import lk.ijse.posbackend.dto.CustomerDTO;
import lk.ijse.posbackend.entity.Customer;
import lk.ijse.posbackend.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Override
    public void saveCustomer( CustomerDTO customerDTO) {
        customerRepository.save(new Customer(customerDTO.getId(),customerDTO.getName(),customerDTO.getAddress()));
//  throw new UnsupportedOperationException("Not supported yet.");
//        throw new NullPointerException("Null Value");

    }

    @Override
    public void updateCustomer(CustomerDTO customerDTO) {
        // Fetch existing customer from DB
        Customer existingCustomer = customerRepository.findById(customerDTO.getId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerDTO.getId()));

        // Update fields
        existingCustomer.setName(customerDTO.getName());
        existingCustomer.setAddress(customerDTO.getAddress());

        // Save updated entity
        customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(String id) {
        customerRepository.deleteById(id);
    }



    @Override
    public List<CustomerDTO> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(c -> new CustomerDTO(
                        c.getId(),
                        c.getName(),
                        c.getAddress()))
                .toList();
    }
}
