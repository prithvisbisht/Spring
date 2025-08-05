package com.learning.springTutorial.jpa.repository;

import com.learning.springTutorial.jpa.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
