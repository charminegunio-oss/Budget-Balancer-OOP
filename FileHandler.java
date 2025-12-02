
import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "accounts.txt";

    public static void saveAccounts(BankAccount[] accounts, int count) {
        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(FILE_NAME), "UTF-8"))) {

            for (int i = 0; i < count; i++) {
                pw.println(accounts[i].toFileFormat());
            }
            System.out.println("Accounts saved to file successfully.");

        } catch (Exception e) {
            System.out.println("Error saving accounts.");
        }
    }

    public static void loadAccounts(BankAccount[] accounts, int[] countRef) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (Scanner sc = new Scanner(file, "UTF-8")) {

            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                String type = data[0];
                String accNum = data[1];
                String holder = data[2];
                double balance = Double.parseDouble(data[3]);

                switch (type) {
                    case "CHECKING" ->
                        accounts[countRef[0]++]
                                = new CheckingAccount(accNum, holder, balance,
                                        Double.parseDouble(data[4]));

                    case "SAVINGS" ->
                        accounts[countRef[0]++]
                                = new SavingsAccount(accNum, holder, balance,
                                        Double.parseDouble(data[4]));

                    case "STUDENT" ->
                        accounts[countRef[0]++]
                                = new StudentAccount(accNum, holder, balance,
                                        Boolean.parseBoolean(data[4]));
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading accounts.");
        }
    }
}
