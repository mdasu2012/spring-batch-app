package com.example.spring.batch.Spring_Batch_Processing.config;

import com.example.spring.batch.Spring_Batch_Processing.entity.Customer;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {
    @Override
    public @Nullable Customer process(Customer customer) throws Exception {

        customer.setFirstName(customer.getFirstName().toUpperCase());
        customer.setLastName(customer.getLastName().toUpperCase());
        return customer;
    }
}
