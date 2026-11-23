package bw.ac.bac.banking.model;
import java.math.BigDecimal;
public class ChequeAccount extends Account {
    public ChequeAccount(long id,long customerId,String number,BigDecimal balance,String branch){super(id,customerId,number,balance,branch);}
    @Override public String getAccountType(){return "CHEQUE";}
}
