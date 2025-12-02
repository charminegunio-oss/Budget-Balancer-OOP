
public class SavingsAccount extends BankAccount {

    private final double interestRate;

    public SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String details() {
        return String.format("Savings Account %s (%s): ₱%.2f, Interest: %.2f%%",
                accountNumber, holderName, balance, interestRate);
    }

    @Override
    public String toFileFormat() {
        return "SAVINGS," + accountNumber + "," + holderName + "," + balance + "," + interestRate;
    }
}
