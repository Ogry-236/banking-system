package bw.ac.bac.banking.model;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class InvestmentAccount extends Account implements InterestBearing {
    public static final BigDecimal MINIMUM_OPENING_DEPOSIT = new BigDecimal("500.00");
    public static final BigDecimal MONTHLY_RATE = new BigDecimal("0.05");
    public InvestmentAccount(long id,long customerId,String number,BigDecimal balance,String branch){super(id,customerId,number,balance,branch);}
    @Override public String getAccountType(){return "INVESTMENT";}
    @Override public BigDecimal calculateMonthlyInterest(){return balance.multiply(MONTHLY_RATE).setScale(2,RoundingMode.HALF_UP);}
}
