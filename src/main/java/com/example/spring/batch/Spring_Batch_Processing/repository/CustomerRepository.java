package com.example.spring.batch.Spring_Batch_Processing.repository;

import com.example.spring.batch.Spring_Batch_Processing.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository  extends JpaRepository<Customer, Long> {

}
