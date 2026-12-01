package com.paytabs.banking_system.repository;

import com.paytabs.banking_system.model.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    List<TransactionEntity> findByCustomerUsername(String customerUsername);
}
