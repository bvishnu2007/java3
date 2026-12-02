import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter login hour: ");
        int loginHour = sc.nextInt();
        System.out.print("Enter login minutes: ");
        int loginMin = sc.nextInt();
        System.out.print("Enter logout hour: ");
        int logoutHour = sc.nextInt();
        System.out.print("Enter logout minutes: ");
        int logoutMin = sc.nextInt();
        int login = loginHour * 60 + loginMin;
        int logout = logoutHour * 60 + logoutMin;
        int total = logout - login;
        System.out.println("Working Hours: " + total / 60);
        System.out.println("Working Minutes: " + total % 60);
    }
}