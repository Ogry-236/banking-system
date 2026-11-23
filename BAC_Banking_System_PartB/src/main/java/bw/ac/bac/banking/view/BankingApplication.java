package bw.ac.bac.banking.view;

import bw.ac.bac.banking.controller.*;
import bw.ac.bac.banking.dao.UserDAO;
import bw.ac.bac.banking.model.*;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class BankingApplication extends Application {
    private final LoginController loginController=new LoginController();
    private final RegistrationController registrationController=new RegistrationController();
    private final AccountController accountController=new AccountController();
    private Stage stage; private UserDAO.UserRecord session; private Instant lastActivity;
    private static final long SESSION_TIMEOUT_SECONDS=900;

    @Override public void start(Stage stage){
        this.stage=stage;stage.setTitle("BAC Banking System");showLogin();stage.show();
    }
    private void showLogin(){
        Label title=heading("BAC Banking System");
        TextField username=new TextField();username.setPromptText("Username");
        PasswordField password=new PasswordField();password.setPromptText("Password");
        Button login=new Button("Log in"), register=new Button("Create customer account");
        Label message=new Label();
        login.setOnAction(e->{try{
            session=loginController.login(username.getText().trim(),password.getText());
            lastActivity=Instant.now();showDashboard();
        }catch(Exception ex){message.setText(ex.getMessage());}});
        register.setOnAction(e->showRegistration());
        VBox box=new VBox(12,title,username,password,login,register,message);
        box.setPadding(new Insets(28));box.setMaxWidth(390);box.setStyle("-fx-background-color:white;-fx-background-radius:12;");
        showCentered(box);
    }
    private void showRegistration(){
        TextField first=new TextField(),last=new TextField(),address=new TextField(),contact=new TextField(),employer=new TextField(),employerAddress=new TextField(),username=new TextField();
        PasswordField password=new PasswordField();
        first.setPromptText("First name");last.setPromptText("Surname");address.setPromptText("Residential address");
        contact.setPromptText("Contact information");employer.setPromptText("Employer name");employerAddress.setPromptText("Employer address");
        username.setPromptText("Choose username");password.setPromptText("Password (minimum 8 characters)");
        CheckBox employed=new CheckBox("I am employed");
        Label msg=new Label();Button save=new Button("Register");Button back=new Button("Back");
        save.setOnAction(e->{try{
            registrationController.register(first.getText(),last.getText(),address.getText(),contact.getText(),employed.isSelected(),
                employed.isSelected()?employer.getText():null,employed.isSelected()?employerAddress.getText():null,username.getText().trim(),password.getText());
            msg.setText("Registration successful. You can now log in."); 
        }catch(Exception ex){msg.setText(ex.getMessage());}});
        back.setOnAction(e->showLogin());
        VBox box=new VBox(9,heading("Customer Registration"),first,last,address,contact,employed,employer,employerAddress,username,password,save,back,msg);
        box.setPadding(new Insets(22));box.setMaxWidth(430);box.setStyle("-fx-background-color:white;-fx-background-radius:12;");
        showCentered(box);
    }
    private void showDashboard(){
        if(expired()){showLogin();return;}
        lastActivity=Instant.now();
        Label title=heading("Welcome, "+session.username());
        Label role=new Label("Role: "+session.role());
        Button refresh=new Button("Refresh accounts"),open=new Button("Open account"),interest=new Button("Apply monthly interest (Admin)"),logout=new Button("Log out");
        ComboBox<String> type=new ComboBox<>(FXCollections.observableArrayList("SAVINGS","INVESTMENT","CHEQUE"));type.setPromptText("Account type");
        TextField opening=new TextField("0.00");opening.setPromptText("Opening deposit (BWP)");
        TextField accountNumber=new TextField();accountNumber.setPromptText("Account number");
        TextField amount=new TextField();amount.setPromptText("Amount (BWP)");
        Button deposit=new Button("Deposit"),withdraw=new Button("Withdraw"),history=new Button("Transaction history");
        ListView<String> accountList=new ListView<>();accountList.setPrefHeight(180);
        TextArea output=new TextArea();output.setEditable(false);output.setPrefRowCount(7);
        if(session.role().equals("ADMIN"))interest.setVisible(true);else interest.setVisible(false);
        Runnable load=()->{try{
            List<Account> list=accountController.accounts(session.customerId());
            accountList.getItems().clear();
            for(Account a:list)accountList.getItems().add(a.getAccountNumber()+" | "+a.getAccountType()+" | BWP "+a.getBalance());
        }catch(Exception ex){output.setText(ex.getMessage());}};
        refresh.setOnAction(e->{touch();load.run();});
        open.setOnAction(e->{try{touch();String n=accountController.open(session.customerId(),type.getValue(),opening.getText());output.setText("Account opened: "+n);load.run();}catch(Exception ex){output.setText(ex.getMessage());}});
        deposit.setOnAction(e->{try{touch();accountController.deposit(session.customerId(),accountNumber.getText().trim(),amount.getText().trim());output.setText("Deposit completed.");load.run();}catch(Exception ex){output.setText(ex.getMessage());}});
        withdraw.setOnAction(e->{try{touch();accountController.withdraw(session.customerId(),accountNumber.getText().trim(),amount.getText().trim());output.setText("Withdrawal completed.");load.run();}catch(Exception ex){output.setText(ex.getMessage());}});
        history.setOnAction(e->{try{touch();Account selected=findAccount(accountNumber.getText().trim());if(selected==null)throw new IllegalArgumentException("Enter an account number belonging to your profile.");
            StringBuilder b=new StringBuilder("TRANSACTION HISTORY\n");for(BankTransaction t:accountController.history(selected.getId()))b.append(t.getDate()).append(" | ").append(t.getType()).append(" | BWP ").append(t.getAmount()).append(" | Balance: ").append(t.getBalanceAfter()).append("\n");output.setText(b.toString());
        }catch(Exception ex){output.setText(ex.getMessage());}});
        interest.setOnAction(e->{try{touch();accountController.applyInterest();output.setText("Monthly interest processed.");load.run();}catch(Exception ex){output.setText(ex.getMessage());}});
        logout.setOnAction(e->{session=null;showLogin();});
        VBox box=new VBox(10,title,role,new HBox(8,refresh,logout),new Label("Your accounts"),accountList,
            new Label("Open account"),new HBox(8,type,opening,open),new Label("Transactions"),
            new HBox(8,accountNumber,amount),new HBox(8,deposit,withdraw,history,interest),output);
        box.setPadding(new Insets(22));box.setMaxWidth(850);box.setStyle("-fx-background-color:white;-fx-background-radius:12;");
        showCentered(box);load.run();
    }
    private Account findAccount(String number)throws Exception{
        for(Account a:accountController.accounts(session.customerId()))if(a.getAccountNumber().equals(number))return a;return null;
    }
    private boolean expired(){return session!=null&&lastActivity!=null&&Instant.now().getEpochSecond()-lastActivity.getEpochSecond()>SESSION_TIMEOUT_SECONDS;}
    private void touch(){if(expired()){session=null;showLogin();}else lastActivity=Instant.now();}
    private Label heading(String text){Label l=new Label(text);l.setStyle("-fx-font-size:22px;-fx-font-weight:bold;-fx-text-fill:#16345c;");return l;}
    private void showCentered(VBox box){StackPane pane=new StackPane(box);pane.setPadding(new Insets(25));pane.setStyle("-fx-background-color:#eaf0f7;");stage.setScene(new Scene(pane,950,760));}
    public static void main(String[] args){launch(args);}
}
