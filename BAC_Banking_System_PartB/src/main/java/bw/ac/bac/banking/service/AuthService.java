package bw.ac.bac.banking.service;
import bw.ac.bac.banking.dao.*;
import bw.ac.bac.banking.model.Customer;
import bw.ac.bac.banking.util.PasswordUtil;
import java.sql.SQLException;

public class AuthService {
    private final CustomerDAO customers=new CustomerDAO(); private final UserDAO users=new UserDAO();
    public long register(Customer c,String username,String password)throws SQLException{
        validateText(username,"Username");if(password==null||password.length()<8)throw new IllegalArgumentException("Password must contain at least 8 characters.");
        if(c.isEmployed()&&(blank(c.getEmployerName())||blank(c.getEmployerAddress())))throw new IllegalArgumentException("Employer name and address are required for employed customers.");
        if(!c.isEmployed()&&(c.getEmployerName()!=null||c.getEmployerAddress()!=null))throw new IllegalArgumentException("Employer details should only be supplied for employed customers.");
        long id=customers.create(c);users.create(id,username,PasswordUtil.hash(password));return id;
    }
    public UserDAO.UserRecord login(String username,String password)throws SQLException{
        UserDAO.UserRecord u=users.findByUsername(username);
        if(u==null||!PasswordUtil.verify(password,u.passwordHash()))throw new IllegalArgumentException("Invalid username or password.");
        return u;
    }
    private boolean blank(String s){return s==null||s.isBlank();}
    private void validateText(String s,String field){if(blank(s))throw new IllegalArgumentException(field+" is required.");}
}
