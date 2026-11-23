package bw.ac.bac.banking.model;
import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Account {
    private long id, customerId;
    private String accountNumber, branch;
    protected BigDecimal balance;
    protected Account(long id, long customerId, String accountNumber, BigDecimal balance, String branch) {
        this.id=id; this.customerId=customerId; this.accountNumber=accountNumber;
        this.balance=balance.setScale(2, RoundingMode.HALF_UP); this.branch=branch;
    }
    public abstract String getAccountType();
    public void deposit(BigDecimal amount) {
        validatePositive(amount); balance=balance.add(amount).setScale(2,RoundingMode.HALF_UP);
    }
    public void withdraw(BigDecimal amount) {
        validatePositive(amount);
        if (balance.compareTo(amount)<0) throw new IllegalArgumentException("Insufficient funds.");
        balance=balance.subtract(amount).setScale(2,RoundingMode.HALF_UP);
    }
    protected void validatePositive(BigDecimal amount) {
        if (amount==null || amount.compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("Amount must be greater than zero.");
        if (amount.scale()>2) throw new IllegalArgumentException("Amount cannot have more than two decimal places.");
    }
    public long getId(){return id;} public void setId(long id){this.id=id;}
    public long getCustomerId(){return customerId;} public String getAccountNumber(){return accountNumber;}
    public BigDecimal getBalance(){return balance;} public String getBranch(){return branch;}
    public void setBalance(BigDecimal balance){this.balance=balance.setScale(2,RoundingMode.HALF_UP);}
}
