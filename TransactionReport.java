package reports;
import Transaction.Account;
public class TransactionReport{
public static void generateReport(Account account){
System.out.println("---TRANSACTION REPORT---");
System.out.println("Account Number:"+ account.getAccountNum());
System.out.println("Current Balance: Rs. "+account.getBalance());
}
}
