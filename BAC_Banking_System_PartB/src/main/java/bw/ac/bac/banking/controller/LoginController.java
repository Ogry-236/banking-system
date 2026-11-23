package bw.ac.bac.banking.controller;
import bw.ac.bac.banking.dao.UserDAO;
import bw.ac.bac.banking.service.AuthService;
import java.sql.SQLException;
public class LoginController {
    private final AuthService auth=new AuthService();
    public UserDAO.UserRecord login(String username,String password)throws SQLException{return auth.login(username,password);}
}
