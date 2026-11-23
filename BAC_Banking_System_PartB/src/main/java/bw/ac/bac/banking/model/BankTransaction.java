package bw.ac.bac.banking.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public class BankTransaction {
    private final long id, accountId;
    private final String type, description;
    private final BigDecimal amount, balanceAfter;
    private final LocalDateTime date;
    public BankTransaction(long id,long accountId,String type,BigDecimal amount,LocalDateTime date,String description,BigDecimal balanceAfter){
        this.id=id;this.accountId=accountId;this.type=type;this.amount=amount;this.date=date;this.description=description;this.balanceAfter=balanceAfter;
    }
    public long getId(){return id;} public long getAccountId(){return accountId;} public String getType(){return type;}
    public BigDecimal getAmount(){return amount;} public LocalDateTime getDate(){return date;}
    public String getDescription(){return description;} public BigDecimal getBalanceAfter(){return balanceAfter;}
}
