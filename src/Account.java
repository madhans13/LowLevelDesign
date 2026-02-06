public class Account {
    private int accountNo;
    private int balance;
    private int pin;
    private boolean resetPin;

    public Account(int accountNo, int amount) {
        this.accountNo = accountNo;
        this.balance = amount;
        resetPin = false;
    }

    public int getAccountNo() {
        return this.accountNo;
    }

    public void deposit(int amount) {
        this.balance += amount;
    }

    public boolean withDraw(int amount) {
        if((this.balance - amount) < 0) return false;
        this.balance -= amount;
        return true;
    }

    public boolean isResetPin() {
        return this.resetPin;
    }

    public void setPin(int pin) {
        this.pin = pin;
        this.resetPin = true;
    }

    public int getPin() {
        return this.pin;
    }

    @Override
    public String toString() {
        return "{" +
                "accountNo=" + accountNo +
                ", balance=" + balance +
                '}';
    }
}
