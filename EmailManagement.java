public 
import java.util.*;

public class EmailManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<String> emails = new HashSet<>();

        int choice;

        do {
            System.out.println("\n1. Add Email");
            System.out.println("2. Search Email");
            System.out.println("3. Remove Email");
            System.out.println("4. Display Emails");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter email: ");
                    String email = sc.next();

                    if (emails.add(email)) {
                        System.out.println("Email Added Successfully");
                    } else {
                        System.out.println("Email Already Exists");
                    }
                    break;

                case 2:
                    System.out.print("Enter email to search: ");
                    String searchEmail = sc.next();

                    if (emails.contains(searchEmail)) {
                        System.out.println("Email Found");
                    } else {
                        System.out.println("Email Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter email to remove: ");
                    String removeEmail = sc.next();

                    if (emails.remove(removeEmail)) {
                        System.out.println("Email Removed Successfully");
                    } else {
                        System.out.println("Email Not Found");
                    }
                    break;

                case 4:
                    if (emails.isEmpty()) {
                        System.out.println("No Emails Available");
                    } else {
                        System.out.println("Unique Email Addresses:");

                        for (String e : emails) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
 {
    
}
