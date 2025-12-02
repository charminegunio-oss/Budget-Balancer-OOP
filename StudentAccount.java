
public class StudentAccount extends BankAccount {

    private final boolean hasScholarship;

    public StudentAccount(String accountNumber, String holderName, double balance, boolean hasScholarship) {
        super(accountNumber, holderName, balance);
        this.hasScholarship = hasScholarship;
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
        return String.format("Student Account %s (%s): ₱%.2f, Scholarship: %s",
                accountNumber, holderName, balance, hasScholarship ? "Yes" : "No");
    }

    @Override
    public String toFileFormat() {
        return "STUDENT," + accountNumber + "," + holderName + "," + balance + "," + hasScholarship;
    }
}
