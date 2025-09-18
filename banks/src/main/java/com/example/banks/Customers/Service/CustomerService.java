package com.example.banks.Customers.Service;

import com.example.banks.Customers.DTO.AccountDTO;
import com.example.banks.Customers.DTO.AccDTO;
import com.example.banks.Customers.DTO.LoanDTO;
import com.example.banks.Customers.Entity.CustomerEntity;
import com.example.banks.Customers.Repository.CustomerJDBC;
import com.example.banks.Customers.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    CustomerJDBC customerJDBC;



    // Create
    public List<CustomerEntity> createCust(List<CustomerEntity> customerEntities) {
        return customerRepository.saveAll(customerEntities);
    }



    // Update
    public CustomerEntity UpdateCust(Long customer_id, CustomerEntity customerEntity) {
        return customerRepository.findById(customer_id)
                .map(existingCust -> {
                    existingCust.setFirst_name(customerEntity.getFirst_name());
                    existingCust.setLast_name(customerEntity.getLast_name());
                    existingCust.setEmail(customerEntity.getEmail());
                    existingCust.setPhone(customerEntity.getPhone());
                    existingCust.setJoin_date(customerEntity.getJoin_date());

                    return customerRepository.save(existingCust);
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with id: " + customer_id
                ));
    }

    public List<AccountDTO> getCustomersAccountTypeAndBalance(){
        return customerJDBC.findCustomersAccountTypeAndBalance();
    }

    public List<AccDTO> getCustomerAccountBalanceExceed(int minBalance){
        return customerJDBC.findCustomerAccountsBalanceExceed(minBalance);
    }

    public List<LoanDTO> getCustomerNotPerformTransaction(int year, String status){
        return customerJDBC.findByCustomerNotPerformTransaction(year, status);
    }




}


