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
        balance += amount;
    }

    @Override
    public String toString() {
        return "Player: " + name + "\nBalance: " + balance + "\nPeak Balance: " + peak;
    }

}