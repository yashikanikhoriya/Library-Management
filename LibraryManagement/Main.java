import java.util.*;

public class Main {

    public static void main(String[] args) {

        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        String role = Login.login();

        if (role.equals("invalid")) {
            return;
        }

        while (true) {

            System.out.println("\n===== LIBRARY SYSTEM =====");

            if (role.equals("admin")) {

                System.out.println("1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Issue Book");
                System.out.println("4. Return Book");
                System.out.println("5. Reports");
                System.out.println("6. Exit");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1: lib.addBook(); break;
                    case 2: lib.viewBooks(); break;
                    case 3: lib.issueBook(); break;
                    case 4: lib.returnBook(); break;
                    case 5: lib.showReports(); break;
                    case 6: System.exit(0);
                    default: System.out.println("Invalid choice");
                }
            }

            else {

                System.out.println("1. View Books");
                System.out.println("2. Issue Book");
                System.out.println("3. Return Book");
                System.out.println("4. Exit");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1: lib.viewBooks(); break;
                    case 2: lib.issueBook(); break;
                    case 3: lib.returnBook(); break;
                    case 4: System.exit(0);
                    default: System.out.println("Invalid choice");
                }
            }
        }
    }
}