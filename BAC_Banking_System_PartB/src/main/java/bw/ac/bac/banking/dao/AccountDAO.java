package bw.ac.bac.banking.dao;
import bw.ac.bac.banking.model.*;
import bw.ac.bac.banking.util.Database;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class AccountDAO {
    public long create(long customerId,String number,String type,BigDecimal opening,String branch,Connection c)throws SQLException{
        try(PreparedStatement p=c.prepareStatement("INSERT INTO accounts(account_number,customer_id,account_type,balance,branch) VALUES(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
            p.setString(1,number);p.setLong(2,customerId);p.setString(3,type);p.setBigDecimal(4,opening);p.setString(5,branch);p.executeUpdate();
            try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getLong(1);}
        }throw new SQLException("Account could not be created.");
    }
    public List<Account> findByCustomer(long customerId)throws SQLException{
        List<Account> list=new ArrayList<>();
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM accounts WHERE customer_id=? AND active=TRUE ORDER BY account_id")){
            p.setLong(1,customerId);try(ResultSet r=p.executeQuery()){while(r.next())list.add(map(r));}
        }return list;
    }
    public Account findByNumber(String number,Connection c)throws SQLException{
        try(PreparedStatement p=c.prepareStatement("SELECT * FROM accounts WHERE account_number=? AND active=TRUE FOR UPDATE")){
            p.setString(1,number);try(ResultSet r=p.executeQuery()){if(r.next())return map(r);}
        }return null;
    }
    public void updateBalance(long id,BigDecimal balance,Connection c)throws SQLException{
        try(PreparedStatement p=c.prepareStatement("UPDATE accounts SET balance=? WHERE account_id=?")){
            p.setBigDecimal(1,balance);p.setLong(2,id);p.executeUpdate();
        }
    }
    private Account map(ResultSet r)throws SQLException{
        long id=r.getLong("account_id"),cid=r.getLong("customer_id");String n=r.getString("account_number"),t=r.getString("account_type");
        BigDecimal b=r.getBigDecimal("balance");String branch=r.getString("branch");
        return switch(t){case "SAVINGS"->new SavingsAccount(id,cid,n,b,branch);case "INVESTMENT"->new InvestmentAccount(id,cid,n,b,branch);default->new ChequeAccount(id,cid,n,b,branch);};
    }
}
