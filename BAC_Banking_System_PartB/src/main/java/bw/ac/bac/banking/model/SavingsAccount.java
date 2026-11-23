package bw.ac.bac.banking.model;
import java.math.BigDecimal;
public class SavingsAccount extends Account implements InterestBearing {
    public static final BigDecimal MONTHLY_RATE = new BigDecimal("0.0005");
    public SavingsAccount(long id,long customerId,String number,BigDecimal balance,String branch){super(id,customerId,number,balance,branch);}
    @Override public String getAccountType(){return "SAVINGS";}
    @Override public void withdraw(BigDecimal amount){throw new IllegalArgumentException("Savings accounts do not allow withdrawals.");}
    @Override public BigDecimal calculateMonthlyInterest(){return balance.multiply(MONTHLY_RATE).setScale(2,java.math.RoundingMode.HALF_UP);}
}
