package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.CustomerProfile; import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile,Long>{ }
