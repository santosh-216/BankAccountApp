import java.util.UUID;

public class HDFCAccount implements BankAccountInterface{
    private String name;
    private String accountNo;
    private double balance;
    private String password;
    final double interest = 5.2;

    public HDFCAccount() {
    }

    public HDFCAccount(String name,double balance, String password) {
        this.name = name;
        this.accountNo = String.valueOf(UUID.randomUUID());
        this.balance = balance;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getInterest() {
        return interest;
    }



    @Override
    public String fetchBalance(String password) {
        if(this.password.equals(password)){
            return "your account balance is :"+this.balance;
        }
        return "incorrect password";
    }

    @Override
    public String addMoney(double amount) {
        if(amount>0){
            this.balance+=amount;
            return "your account balance has been updated current balance is :"+this.balance;
        }
        return "please enter valid amount";
    }

    @Override
    public String withdrawMoney(String password, double amount) {

        if(this.password.equals(password)) {
            if (amount <= this.balance) {
                this.balance -= amount;
                return "your account has been updated current balance is :" + this.balance;
            }
            else {
                return "insufficient Balance";
            }
        }
        return  "Incorrect Password......!";
    }

    @Override
    public String changePassword(String newPassword, String oldPassword) {
        if(this.password.equals(oldPassword)){
            this.password = newPassword;
            return  "your password has been updated";
        }

        return "incorrect Password...!";

    }

    @Override
    public String calculateInterest(int years) {
        return "Interest for "+years+" years is "+(this.balance*years*interest)/100;
    }
}
