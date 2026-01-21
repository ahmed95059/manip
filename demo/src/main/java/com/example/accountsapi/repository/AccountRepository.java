package com.example.accountsapi.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.accountsapi.model.Account;

@Repository
public interface AccountRepository extends MongoRepository<Account, String> {
}
