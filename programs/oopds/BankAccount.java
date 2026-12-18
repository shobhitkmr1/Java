package oopds;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Encapsulated bank account demonstrating BigDecimal currency precision,
 * invariant guards, and an immutable transaction ledger.
 */
public class BankAccount {

    private final String accountNumber;
    private BigDecimal balance;
    private final List<String> ledger = new ArrayList<>();

    public BankAccount(String accountNumber, BigDecimal initialDeposit) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required.");
        }
        if (initialDeposit == null || initialDeposit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.balance = initialDeposit;
        this.ledger.add("OPEN:" + initialDeposit);
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance = balance.add(amount);
        ledger.add("DEPOSIT:" + amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount.compareTo(balance) > 0) {
            throw new IllegalStateException("Insufficient balance.");
        }
        balance = balance.subtract(amount);
        ledger.add("WITHDRAW:" + amount);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getLedger() {
        return Collections.unmodifiableList(ledger);
    }

    public static void main(String[] args) {
        BankAccount acct = new BankAccount("ACC-1001", new BigDecimal("500.00"));
        acct.deposit(new BigDecimal("150.50"));
        acct.withdraw(new BigDecimal("100.00"));
        System.out.println("Account " + acct.getAccountNumber() + " balance: " + acct.getBalance());
    }
}
