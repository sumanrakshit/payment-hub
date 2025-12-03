package com.transaction.fund.repo;

import com.transaction.fund.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransferRepository extends JpaRepository<Transfer,Integer> {
    Optional<Transfer> findByClientTransactionId(String clientTransactionId);
}
