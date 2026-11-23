package bw.ac.bac.banking.controller;
import bw.ac.bac.banking.model.Customer;
import bw.ac.bac.banking.service.AuthService;
import java.sql.SQLException;
public class RegistrationController {
    private final AuthService auth=new AuthService();
    public long register(String first,String last,String address,String contact,boolean employed,String employer,String employerAddress,String username,String password)throws SQLException{
        return auth.register(new Customer(first,last,address,contact,employed,employer,employerAddress),username,password);
    }
}
