package bw.ac.bac.banking.controller;
import bw.ac.bac.banking.model.*;
import bw.ac.bac.banking.service.BankingService;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
public class AccountController {
    private final BankingService service=new BankingService();
    public String open(long customerId,String type,String amount)throws SQLException{return service.openAccount(customerId,type,new BigDecimal(amount),"Gaborone");}
    public void deposit(long customerId,String number,String amount)throws SQLException{service.deposit(customerId,number,new BigDecimal(amount));}
    public void withdraw(long customerId,String number,String amount)throws SQLException{service.withdraw(customerId,number,new BigDecimal(amount));}
    public List<Account> accounts(long customerId)throws SQLException{return service.getAccounts(customerId);}
    public List<BankTransaction> history(long accountId)throws SQLException{return service.getHistory(accountId);}
    public void applyInterest()throws SQLException{service.applyMonthlyInterest();}
}
