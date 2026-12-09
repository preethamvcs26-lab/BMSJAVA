
import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student email: ");
        String email = sc.nextLine();

              System.out.println("\n1. Length: " + email.length());

              int at = email.indexOf("@");
        String username = email.substring(0, at);
        System.out.println("2. Username: " + username);

                String domain = email.substring(at + 1);
        System.out.println("3. Domain: " + domain);

        if (domain.equalsIgnoreCase("bmsce.ac.in")) {
            System.out.println("Belongs to BMSCE institution");
        } else {
            System.out.println("Does not belong to BMSCE institution");
        }

        
        String lower = email.toLowerCase();
        System.out.println("4. Lowercase Email: " + lower);
        System.out.print("Enter registration number prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("5. Email starts with the given prefix");
        } else {
            System.out.println("5. Email does not start with the given prefix");
        }

             if (email.toLowerCase().endsWith("bmsce.ac.in")) {
            System.out.println("6. Email ends with valid domain");
        } else {
            System.out.println("6. Email does not end with valid domain");
        }
        String updated = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("7. Updated Email: " + updated);

              System.out.print("Enter sequence to search: ");
        String sequence = sc.nextLine();

        if (email.contains(sequence)) {
            System.out.println("8. Email contains " + sequence);
        } else {
            System.out.println("8. Email does not contain " + sequence);
        }

              String trimmed = email.trim();
        System.out.println("9. Trimmed Email: " + trimmed);

               System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim())) {
            System.out.println("10. Both email addresses are identical");
        } else {
            System.out.println("10. Email addresses are different");
        }

        sc.close();
    }
}
