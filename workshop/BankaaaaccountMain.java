package workshop;

public class BankaaaaccountMain
{
    public static void main (String[] args)
    {
    BankAccount B1= new BankAccount();
    B1.setaccountNumber(9876543210l);
    B1.setBalance(12345.67);
    B1.setname("Devendra");
    System.out.println("Initial Balance is " +B1.getBalance());
    B1.depositMoney(5000.79);
    System.out.println("Balance after deposit is " +B1.getBalance());
    boolean result=B1.withdraw(3000); 
    System.out.println("Balance after withdraw is " +B1.getBalance());
}
}