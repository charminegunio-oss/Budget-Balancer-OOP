
public class CheckingAccount extends BankAccount {

    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String holderName, double balance, double overdraftLimit) {
        super(accountNumber, holderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String details() {
        return String.format("Checking Account %s (%s): ₱%.2f, Overdraft: ₱%.2f",
                accountNumber, holderName, balance, overdraftLimit);
    }

    @Override
    public String toFileFormat() {
        return "CHECKING," + accountNumber + "," + holderName + "," + balance + "," + overdraftLimit;
    }
}
