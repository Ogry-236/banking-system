package bw.ac.bac.banking.service;
import bw.ac.bac.banking.dao.*;
import bw.ac.bac.banking.model.*;
import bw.ac.bac.banking.util.Database;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class BankingService {
    private final AccountDAO accounts=new AccountDAO(); private final TransactionDAO transactions=new TransactionDAO(); private final CustomerDAO customers=new CustomerDAO();
    public String openAccount(long customerId,String type,BigDecimal opening,String branch)throws SQLException{
        Customer customer=customers.findById(customerId);if(customer==null)throw new IllegalArgumentException("Customer does not exist.");
        if(opening==null||opening.compareTo(BigDecimal.ZERO)<0)throw new IllegalArgumentException("Opening deposit cannot be negative.");
        String normalized=type.toUpperCase(Locale.ROOT);
        if(!Set.of("SAVINGS","INVESTMENT","CHEQUE").contains(normalized))throw new IllegalArgumentException("Select a valid account type.");
        if(normalized.equals("INVESTMENT")&&opening.compareTo(InvestmentAccount.MINIMUM_OPENING_DEPOSIT)<0)throw new IllegalArgumentException("Investment accounts require an opening deposit of at least BWP 500.00.");
        if(normalized.equals("CHEQUE")&&!customer.isEmployed())throw new IllegalArgumentException("Only employed customers can open Cheque accounts.");
        if(normalized.equals("CHEQUE")&&(blank(customer.getEmployerName())||blank(customer.getEmployerAddress())))throw new IllegalArgumentException("Employer name and address are required.");
        String number="BAC"+System.currentTimeMillis()+String.format("%03d",new Random().nextInt(1000));
        try(Connection c=Database.getConnection()){
            c.setAutoCommit(false);
            try{
                long id=accounts.create(customerId,number,normalized,opening,blank(branch)?"Gaborone":branch,c);
                if(opening.compareTo(BigDecimal.ZERO)>0)transactions.insert(id,"DEPOSIT",opening,"Opening deposit",opening,c);
                c.commit();return number;
            }catch(Exception e){c.rollback();throw e;}
        }
    }
    public void deposit(long customerId,String number,BigDecimal amount)throws SQLException{transact(customerId,number,amount,"DEPOSIT");}
    public void withdraw(long customerId,String number,BigDecimal amount)throws SQLException{transact(customerId,number,amount,"WITHDRAWAL");}
    private void transact(long customerId,String number,BigDecimal amount,String type)throws SQLException{
        if(amount==null||amount.compareTo(BigDecimal.ZERO)<=0||amount.scale()>2)throw new IllegalArgumentException("Enter a positive amount with no more than two decimal places.");
        try(Connection c=Database.getConnection()){
            c.setAutoCommit(false);
            try{
                Account a=accounts.findByNumber(number,c);if(a==null || a.getCustomerId()!=customerId)throw new IllegalArgumentException("Account not found for this customer.");
                if(type.equals("DEPOSIT"))a.deposit(amount);else a.withdraw(amount);
                accounts.updateBalance(a.getId(),a.getBalance(),c);
                transactions.insert(a.getId(),type,amount,type.equals("DEPOSIT")?"Customer deposit":"Customer withdrawal",a.getBalance(),c);
                c.commit();
            }catch(Exception e){c.rollback();throw e;}
        }
    }
    public void applyMonthlyInterest()throws SQLException{
        try(Connection c=Database.getConnection()){
            c.setAutoCommit(false);
            try(PreparedStatement p=c.prepareStatement("SELECT * FROM accounts WHERE active=TRUE AND account_type IN ('SAVINGS','INVESTMENT') FOR UPDATE");
                ResultSet r=p.executeQuery()){
                while(r.next()){
                    long id=r.getLong("account_id");BigDecimal balance=r.getBigDecimal("balance");
                    BigDecimal rate=r.getString("account_type").equals("SAVINGS")?SavingsAccount.MONTHLY_RATE:InvestmentAccount.MONTHLY_RATE;
                    BigDecimal interest=balance.multiply(rate).setScale(2,java.math.RoundingMode.HALF_UP);
                    if(interest.compareTo(BigDecimal.ZERO)>0){
                        BigDecimal updated=balance.add(interest);
                        accounts.updateBalance(id,updated,c);transactions.insert(id,"INTEREST",interest,"Monthly interest credit",updated,c);
                    }
                }
                c.commit();
            }catch(Exception e){c.rollback();throw e;}
        }
    }
    public List<Account> getAccounts(long customerId)throws SQLException{return accounts.findByCustomer(customerId);}
    public List<BankTransaction> getHistory(long accountId)throws SQLException{return transactions.findByAccount(accountId);}
    private boolean blank(String s){return s==null||s.isBlank();}
}
