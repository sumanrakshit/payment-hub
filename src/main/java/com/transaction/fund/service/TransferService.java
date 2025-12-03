package com.transaction.fund.service;

import com.transaction.fund.entity.Account;
import com.transaction.fund.entity.Transfer;
import com.transaction.fund.entity.TransferStatus;
import com.transaction.fund.payload.TransferRequest;
import com.transaction.fund.payload.TransferResponse;
import com.transaction.fund.repo.AccountRepository;
import com.transaction.fund.repo.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;

@Service
public class TransferService {
    private AccountRepository accountRepository;
    private TransferRepository transferRepository;

    @Autowired
    public TransferService(AccountRepository accountRepository,TransferRepository transferRepository)
    {
        this.accountRepository=accountRepository;
        this.transferRepository=transferRepository;
    }

    @Transactional
    public TransferResponse transferProcess(TransferRequest transferRequest)
    {
        //Check idempotency
       Optional< Transfer> existing=transferRepository.findByClientTransactionId(transferRequest.getClientTransactionId());
       if(existing.isPresent())
       {
           Transfer t=existing.get();
           TransferResponse response=new TransferResponse(t.getClientTransactionId(),t.getStatus().name(),"Already processed");

       }

        // 2) Create a PENDING transfer record (optional but good practice)
        Transfer transfer = new Transfer();
        transfer.setClientTransactionId(transferRequest.getClientTransactionId());
        transfer.setFromAccountId(transferRequest.getFromAccountId());
        transfer.setToAccountId(transferRequest.getToAccountId());
        transfer.setAmount(transferRequest.getAmount());
        transfer.setStatus(TransferStatus.PENDING);
        transfer.setCreatedAt(Instant.now());
        transferRepository.save(transfer);

        Account from=accountRepository.findById(transferRequest.getFromAccountId()).orElseThrow(()->new RuntimeException("No debit account found"));
        Account to=accountRepository.findById(transferRequest.getToAccountId()).orElseThrow(()->new RuntimeException("No Credit account found"));

        from.debit(transferRequest.getAmount());
        to.credit(transferRequest.getAmount());

        transfer.setStatus(TransferStatus.SUCCESS);
        transfer.setCreatedAt(Instant.now());

        transferRepository.save(transfer);

        return new TransferResponse(
                transfer.getClientTransactionId(),
                transfer.getStatus().name(),
                "Transfer completed"
        );

    }


}
