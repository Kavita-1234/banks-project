package com.example.banks.Customers.ApiResource;

import com.example.banks.Customers.DTO.AccountDTO;
import com.example.banks.Customers.DTO.AccDTO;
import com.example.banks.Customers.DTO.LoanDTO;
import com.example.banks.Customers.Entity.CustomerEntity;
import com.example.banks.Customers.Repository.CustomerRepository;
import com.example.banks.Customers.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@RestController
@RequestMapping("/cust-details")
public class CustomerController{

    @Autowired
    CustomerService customerService;

    @Autowired
    CustomerRepository customerRepository;

    @PostMapping("/create-customer")
    public List<CustomerEntity> createCustomer(@RequestBody List<CustomerEntity> customerEntity){
        return customerService.createCust(customerEntity);
    }

    @PutMapping("/update-cust/{customer_id}")
    public ResponseEntity<CustomerEntity> UpdateCust(@PathVariable Long customer_id, @RequestBody CustomerEntity customerEntity) {
        CustomerEntity updatedCust = customerService.UpdateCust(customer_id, customerEntity);
        return ResponseEntity.ok(updatedCust);
    }

    @DeleteMapping("/delete-customer/{customer_id}")
    public ResponseEntity<CustomerEntity> deleteCustomer(@PathVariable Long customer_id) {
        CustomerEntity existing = customerRepository.findById(customer_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found with id: " + customer_id
                ));

        // First fetch details
        customerRepository.delete(existing); // Then delete

        return ResponseEntity.ok(existing); // return deleted details
    }


    @GetMapping("/get-cust-jdbc")
    public ResponseEntity<List<AccountDTO>> getCustomersAccountTypeAndBalance(){
        List<AccountDTO> result = customerService.getCustomersAccountTypeAndBalance();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/get-acc-jdbc")
    public ResponseEntity<List<AccDTO>> getCustomerAccountBalanceExceed(@RequestParam int minBalance){
        List<AccDTO> result = customerService.getCustomerAccountBalanceExceed(minBalance);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/get-loan-jdbc")
    public ResponseEntity<List<LoanDTO>> getCustomerNotPerformTransaction(@RequestParam int year, @RequestParam String status){
        List<LoanDTO> result = customerService.getCustomerNotPerformTransaction(year, status);
        return ResponseEntity.ok(result);
    }


}
