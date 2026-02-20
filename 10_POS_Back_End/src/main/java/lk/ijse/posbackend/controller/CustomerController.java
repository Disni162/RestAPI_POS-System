package lk.ijse.posbackend.controller;

import jakarta.validation.Valid;
import lk.ijse.posbackend.dto.CustomerDTO;
import lk.ijse.posbackend.service.CustomerServiceImpl;
import lk.ijse.posbackend.util.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin
@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    @Autowired
    private CustomerServiceImpl customerService;

   

    @PostMapping
    public ResponseEntity<APIResponse<String>> saveCustomer(@RequestBody @Valid CustomerDTO customerDTO) {
//
        System.out.println(customerDTO.toString());
        customerService.saveCustomer(customerDTO);
        return new ResponseEntity<>(new APIResponse<>(201,"Customer Saved",null),
                HttpStatus.CREATED);
    }
    @PutMapping
    public ResponseEntity<APIResponse<String>> updateCustomer(@RequestBody CustomerDTO customerDTO) {
        System.out.println(customerDTO.toString());
        customerService.updateCustomer(customerDTO);
        return new ResponseEntity<>(new APIResponse<>(201,"Customer Update",null),
                HttpStatus.CREATED);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteCustomer(@PathVariable String id){
        customerService.deleteCustomer(id);
        return new ResponseEntity<>(new APIResponse<>(201,"Customer Delete",null),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<CustomerDTO>>> getAllCustomers() {

        List<CustomerDTO> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(
                new APIResponse<>(200, "Customers Fetched Successfully", customers)
        );
    }

}
