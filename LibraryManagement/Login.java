import java.util.*;

public class Login {

    static Scanner sc = new Scanner(System.in);

    static String adminUser = "admin";
    static String adminPass = "1234";

    static String normalUser = "user";
    static String userPass = "1234";

    public static String login() {

        System.out.println("===== LOGIN =====");
        System.out.print("Enter Username: ");
        String username = sc.next();

        System.out.print("Enter Password: ");
        String password = sc.next();

        if (username.equals(adminUser) && password.equals(adminPass)) {
            System.out.println("Admin Login Successful!");
            return "admin";
        } 
        else if (username.equals(normalUser) && password.equals(userPass)) {
            System.out.println("User Login Successful!");
            return "user";
        } 
        else {
            System.out.println("Invalid Login!");
            return "invalid";
        }
    }
}