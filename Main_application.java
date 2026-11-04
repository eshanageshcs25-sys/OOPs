import Transaction.Account;
import reports.TransactionReport;
public class Main_application{
public static void main(String[] args){
Account acc=new Account(101,50000);
acc.deposit(20000);
acc.withdraw(15000);
TransactionReport.generateReport(acc);
}
}