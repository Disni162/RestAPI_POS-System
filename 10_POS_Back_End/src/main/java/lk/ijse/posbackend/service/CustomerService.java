package lk.ijse.posbackend.service;

import lk.ijse.posbackend.dto.CustomerDTO;
import lk.ijse.posbackend.repository.CustomerRepository;

import java.util.List;

public interface CustomerService {
    public void saveCustomer(CustomerDTO customerDTO);
    public void updateCustomer(CustomerDTO customerDTO);

    void deleteCustomer(String id);



    List<CustomerDTO> getAllCustomers();
}
