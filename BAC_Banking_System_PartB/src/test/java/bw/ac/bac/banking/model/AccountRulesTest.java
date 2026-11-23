package bw.ac.bac.banking.model;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class AccountRulesTest {
    @Test void savingsRejectsWithdrawals(){
        SavingsAccount a=new SavingsAccount(1,1,"S1",new BigDecimal("100.00"),"Gaborone");
        assertThrows(IllegalArgumentException.class,()->a.withdraw(new BigDecimal("1.00")));
    }
    @Test void investmentAllowsWithdrawalWithinBalance(){
        InvestmentAccount a=new InvestmentAccount(1,1,"I1",new BigDecimal("700.00"),"Gaborone");
        a.withdraw(new BigDecimal("200.00"));
        assertEquals(new BigDecimal("500.00"),a.getBalance());
    }
    @Test void cannotOverdraw(){
        ChequeAccount a=new ChequeAccount(1,1,"C1",new BigDecimal("100.00"),"Gaborone");
        assertThrows(IllegalArgumentException.class,()->a.withdraw(new BigDecimal("101.00")));
    }
    @Test void interestRatesMatchPartA(){
        SavingsAccount s=new SavingsAccount(1,1,"S1",new BigDecimal("10000.00"),"Gaborone");
        InvestmentAccount i=new InvestmentAccount(2,1,"I1",new BigDecimal("10000.00"),"Gaborone");
        assertEquals(new BigDecimal("5.00"),s.calculateMonthlyInterest());
        assertEquals(new BigDecimal("500.00"),i.calculateMonthlyInterest());
    }
}
