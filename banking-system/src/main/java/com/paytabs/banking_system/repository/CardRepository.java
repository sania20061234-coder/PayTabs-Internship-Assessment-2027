package com.paytabs.banking_system.repository;

import com.paytabs.banking_system.model.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<CardEntity, String> {
}