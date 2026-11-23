package bw.ac.bac.banking.dao;
import bw.ac.bac.banking.util.Database;
import java.sql.*;

public class UserDAO {
    public void create(long customerId,String username,String hash)throws SQLException{
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO users(customer_id,username,password_hash,role) VALUES(?,?,?,'CUSTOMER')")){
            p.setLong(1,customerId);p.setString(2,username);p.setString(3,hash);p.executeUpdate();
        }
    }
    public void createAdmin(String username,String hash)throws SQLException{
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO users(username,password_hash,role) VALUES(?,?,'ADMIN')")){
            p.setString(1,username);p.setString(2,hash);p.executeUpdate();
        }
    }
    public UserRecord findByUsername(String username)throws SQLException{
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT user_id,customer_id,username,password_hash,role FROM users WHERE username=? AND active=TRUE")){
            p.setString(1,username);try(ResultSet r=p.executeQuery()){if(r.next())return new UserRecord(r.getLong("user_id"),r.getLong("customer_id"),r.getString("username"),r.getString("password_hash"),r.getString("role"));}
        }return null;
    }
    public record UserRecord(long userId,long customerId,String username,String passwordHash,String role){}
}
