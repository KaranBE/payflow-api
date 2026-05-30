package com.example.payflow.service;

import com.example.payflow.entity.Transaction;
import com.example.payflow.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    /*
     * @Autowired:
     * 
     * What Spring is doing at startup:
     * 1. Component Scanning: Spring scans the project classpath and finds this TransactionService annotated with @Service.
     * 2. Proxy Generation & Bean Registration: Spring Data JPA discovers the TransactionRepository interface,
     *    automatically creates a database proxy bean for it, and registers it in the context.
     * 3. Dependency Injection (DI): Spring instantiates TransactionService and autowires (injects) the
     *    TransactionRepository proxy bean into the transactionRepository field.
     */
    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction sendMoney(Transaction transaction) {
        // As per the specification, balance deduction logic is not required for this task.
        // We just persist the transaction record to H2 database.
        return transactionRepository.save(transaction);
    }

    public java.util.List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
