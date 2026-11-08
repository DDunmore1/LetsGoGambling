
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Player {
    protected String name;
    protected double balance;
    protected double peak;

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public double getPeak() {
        return peak;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPeak(double peak) {
        this.peak = peak;
    }

    public void addBalance(double amount) {
        if(balance + amount < 0) {
            balance = 0;
        }
        else{
            BigDecimal bd = BigDecimal.valueOf(amount);
            bd = bd.setScale(2, RoundingMode.HALF_UP);
            amount = bd.doubleValue();
            balance += amount;
            if(balance > peak){
                peak = balance;
            }
        }
    }

    @Override
    public String toString() {
        return "Player: " + name + "\nBalance: " + balance + "\nPeak Balance: " + peak;
    }

}