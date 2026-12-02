import java.util.Scanner;

public class Fuel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();

        System.out.print("Enter mileage: ");
        double mileage = sc.nextDouble();

        System.out.print("Enter fuel price: ");
        double price = sc.nextDouble();

        double fuel = distance / mileage;
        double cost = fuel * price;

        System.out.println("Fuel Required: " + fuel);
        System.out.println("Total Fuel Cost: " + cost);
    }
}