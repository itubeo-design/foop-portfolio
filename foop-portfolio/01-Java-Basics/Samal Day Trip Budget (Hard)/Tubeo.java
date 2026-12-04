import java.util.Scanner;

public class Tubeo {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        final double boatFare = 30.00;
        final double beachFee = 150.00;
        final double cottage = 1500.00;
        
        String Lname = in.nextLine();
        int pax = in.nextInt();
        int travelT = in.nextInt();
        double budget = in.nextDouble();

        double totalBfare = boatFare * pax * 2;
        double totalBEfare = beachFee * pax;
        
        double total = totalBfare + totalBEfare + cottage;
        
        double perP = total / pax;
        
        int h = travelT / 60;
        int m = travelT % 60;
        
        boolean withBudget = perP <= budget;

        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", Lname);
        System.out.printf("Group Size: %d%n", pax);
        
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", totalBfare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", totalBEfare);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perP);
        System.out.printf("Travel Time: %d hr %d min%n", h, m);
        System.out.printf("Within Budget: %b%n", withBudget);




    }
}