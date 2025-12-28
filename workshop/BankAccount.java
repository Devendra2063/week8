package workshop;
import java.util.*;

public class BankAccount
{
    private long accountNumber;
    private double Balance;
    private String name;
    
    Scanner s=new Scanner (System.in);
    
    
    public void setaccountNumber(long accountNumber)
    {
        this.accountNumber=accountNumber;
    }
    
    public long getaccountNumber()
    {
        return this.accountNumber;
    }
    
     public void setBalance(double Balance)
    {
        this.Balance=Balance;
    }
    
    public double getBalance()
    {
        return this.Balance;
    }
    
     public void setname(String name)
    {
        this.name=name;
    }
    
    public String getname()
    {
        return this.name;
    }
    
    void depositMoney(double deposit)
    {
        Balance= Balance+deposit;
    }
    
    public boolean withdraw(double withdraw)
    {
        boolean result=false;
        if(Balance<withdraw)
        {
            System.out.println("Withdraw Failed");
        }
        else if(Balance>withdraw)
        {
            System.out.println("Withdraw Failed");
            Balance-=Balance-withdraw;
            result=true;
        }
        return result;
    }
}