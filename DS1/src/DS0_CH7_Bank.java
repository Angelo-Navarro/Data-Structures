import java.lang.reflect.Array;
import java.util.ArrayList;

public class DS0_CH7_Bank {
    private String bankName;
    private ArrayList<DS0_CH7_Account> accounts;
    public DS0_CH7_Bank (String name){
        this.bankName = name;
        this.accounts = new ArrayList<>();
    }
    public boolean openAccount (long accountNumber, String customerName, double startingBalance){
        boolean hm = false;
        for (int x = 0; x < accounts.size(); x++){
            if (accounts.get(x).getAccountNumber() == accountNumber){
                hm = true;
                break;
            }
        }
        if (startingBalance <= 0 || hm){
            return false;
        }
        else {
            accounts.add(new DS0_CH7_Account(accountNumber, customerName, startingBalance));
            return true;        }
    }
    public double closeAccount (long accountNumber){
        double diddybalance = -1;
        for (int x = 0;  x < accounts.size(); x++){
            if (accounts.get(x).getAccountNumber() == accountNumber){
                diddybalance = accounts.get(x).getBalance();
                accounts.remove(x);
                break;
            }
        }
        return diddybalance;
    }
    public void setName (String bankName){
        this.bankName = bankName;
    }
    public String getName (){
        return bankName;
    }
    public DS0_CH7_Account getAccount (long AccountNumber){
        for (int x = 0; x < accounts.size(); x++){
            if (accounts.get(x).getAccountNumber() == AccountNumber){
                return accounts.get(x);
            }
        }
        return null;
    }
    public ArrayList<DS0_CH7_Account> getAccounts(){
        return accounts;
    }
}
