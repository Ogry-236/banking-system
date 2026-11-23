package bw.ac.bac.banking.dao;
import bw.ac.bac.banking.model.Customer;
import bw.ac.bac.banking.util.Database;
import java.sql.*;

public class CustomerDAO {
    public long create(Customer c) throws SQLException {
        String sql="INSERT INTO customers(first_name,surname,address,contact_information,employed,employer_name,employer_address) VALUES(?,?,?,?,?,?,?)";
        try(Connection con=Database.getConnection(); PreparedStatement ps=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,c.getFirstName());ps.setString(2,c.getSurname());ps.setString(3,c.getAddress());
            ps.setString(4,c.getContactInformation());ps.setBoolean(5,c.isEmployed());
            ps.setString(6,c.getEmployerName());ps.setString(7,c.getEmployerAddress());ps.executeUpdate();
            try(ResultSet rs=ps.getGeneratedKeys()){if(rs.next())return rs.getLong(1);}
        } throw new SQLException("Customer could not be created.");
    }
    public Customer findById(long id) throws SQLException {
        try(Connection con=Database.getConnection();PreparedStatement ps=con.prepareStatement("SELECT * FROM customers WHERE customer_id=?")){
            ps.setLong(1,id);try(ResultSet rs=ps.executeQuery()){if(rs.next())return map(rs);}
        }return null;
    }
    private Customer map(ResultSet r)throws SQLException{return new Customer(r.getLong("customer_id"),r.getString("first_name"),r.getString("surname"),r.getString("address"),r.getString("contact_information"),r.getBoolean("employed"),r.getString("employer_name"),r.getString("employer_address"));}
}
