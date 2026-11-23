package bw.ac.bac.banking.dao;
import bw.ac.bac.banking.util.Database;
import bw.ac.bac.banking.model.BankTransaction;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class TransactionDAO {
    public void insert(long accountId,String type,BigDecimal amount,String description,BigDecimal balanceAfter,Connection c)throws SQLException{
        try(PreparedStatement p=c.prepareStatement("INSERT INTO transactions(account_id,transaction_type,amount,description,balance_after) VALUES(?,?,?,?,?)")){
            p.setLong(1,accountId);p.setString(2,type);p.setBigDecimal(3,amount);p.setString(4,description);p.setBigDecimal(5,balanceAfter);p.executeUpdate();
        }
    }
    public List<BankTransaction> findByAccount(long accountId)throws SQLException{
        List<BankTransaction> out=new ArrayList<>();
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM transactions WHERE account_id=? ORDER BY transaction_date DESC")){
            p.setLong(1,accountId);try(ResultSet r=p.executeQuery()){while(r.next())out.add(new BankTransaction(r.getLong("transaction_id"),accountId,r.getString("transaction_type"),r.getBigDecimal("amount"),r.getTimestamp("transaction_date").toLocalDateTime(),r.getString("description"),r.getBigDecimal("balance_after")));}
        }return out;
    }
}
