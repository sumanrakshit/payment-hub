package com.transaction.fund.entity;

import com.transaction.fund.exception.InsufficientBalanceException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

import java.math.BigDecimal;


@Entity
public class Account {
    @Id
    private int id;
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal balance;
    @Version
    private Long version;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public void debit(BigDecimal amount)
    {
        if(amount.compareTo(balance)<0)
        {
            throw  new InsufficientBalanceException("Not enough balance for this process");
        }
        this.balance=this.balance.subtract(amount);
    }
    public void credit(BigDecimal amount)
    {
        this.balance=this.balance.add(amount);
    }
}
