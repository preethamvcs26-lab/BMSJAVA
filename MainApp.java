import transaction.Account;
import reports.TransactionReport;

public class MainApp {

    public static void main(String[] args) {

        Account account = new Account(123456, 5000.00);

        account.deposit(1500.00);

        account.withdraw(2000.00);

        TransactionReport report = new TransactionReport();

        report.generate(account);

        System.out.println("\nName: Preetham V");
        System.out.println("USN : 1BM26CS537-T");
    }
}