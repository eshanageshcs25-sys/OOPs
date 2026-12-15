import java.util.Scanner;
public class StudentEmailOperations {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print("Enter student's email address: ");
String rawEmail = scanner.nextLine();
String trimmedEmail = rawEmail.trim();
System.out.println("\n9. Trimmed Email: '" + trimmedEmail + "'");
System.out.println("1. Length of email address: " + trimmedEmail.length());
int atIndex = trimmedEmail.indexOf('@');
if (atIndex != -1) {
String username = trimmedEmail.substring(0, atIndex);
System.out.println("2. Username: " + username);
String domain = trimmedEmail.substring(atIndex + 1);
System.out.println("3. Domain Name: " + domain);
if (domain.equalsIgnoreCase("bmsce.ac.in")) {
System.out.println(" -> Verification: Valid institutional email (belongs to BMSCE).");
} 
else {
System.out.println(" -> Verification: Invalid institutional domain.");
}
} 
else {
System.out.println("2 & 3. Invalid email format (missing '@' symbol).");
}
String lowerEmail = trimmedEmail.toLowerCase();
System.out.println("4. Lowercase Email: " + lowerEmail);
System.out.print("\nEnter prefix to check (e.g., USN/registration number like '1bm'): ");
String prefix = scanner.nextLine();
if (lowerEmail.startsWith(prefix.toLowerCase())) {
System.out.println("5. Prefix Check: Yes, the email starts with '" + prefix + "'.");
} 
else {
System.out.println("5. Prefix Check: No, the email does not start with '" + prefix + "'.");
}
boolean endsWithValidDomain = lowerEmail.endsWith("bmsce.ac.in");
System.out.println("6. Ends with 'bmsce.ac.in': " + endsWithValidDomain);
String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
System.out.println("7. Updated Email (Department Domain): " + updatedEmail);
System.out.print("\nEnter sequence to search for (e.g., 'cse' or '2025'): ");
String sequence = scanner.nextLine();
boolean containsSeq = lowerEmail.contains(sequence.toLowerCase());
System.out.println("8. Contains '" + sequence + "': " + containsSeq);
System.out.print("\nEnter a second email address to compare: ");
String secondEmail = scanner.nextLine().trim();
if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
System.out.println("10. Comparison Result: Both email addresses are identical (ignoring case).");
} 
else {
System.out.println("10. Comparison Result: The email addresses are different.");
}
scanner.close();
}
}
