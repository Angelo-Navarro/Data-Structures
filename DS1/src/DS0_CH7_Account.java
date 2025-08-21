import java.util.ArrayList;
public class DS0_CH7_Account {
    private long accountNumber;
    private String customerName;
    private double balance;
    public DS0_CH7_Account (long accountNumber, String customerName, double balance){
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }
    public boolean deposit (double depositAmount){
        if (depositAmount > 0){
            this.balance += depositAmount;
            return true;
        }
        else{
            return false;
        }
    }
    public boolean withdraw (double amount){
        if (amount > this.balance || amount <= 0){
            return false;
        }
        else{
            this.balance -= amount;
            return true;
        }
    }
    public long getAccountNumber(){
        return this.accountNumber;
    }
    public double getBalance(){
        return this.balance;
    }
    public String getCustomerName(){
        return this.customerName;
    }
}
