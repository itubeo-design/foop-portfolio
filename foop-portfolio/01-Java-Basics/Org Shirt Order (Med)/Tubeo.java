import java.util.Scanner;

public class Tubeo {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);


        final double oShirts = 285.00;
        final int packs = 5;
        
        int shirtsOrdered = in.nextInt();
        in.nextLine();

        String name = in.nextLine();
        
        char size = in.next().charAt(0);
        
        double amountPaid = in.nextDouble();
        
        int packsFive = shirtsOrdered / packs;
        int looseShirt = shirtsOrdered % packs;
        
        double total = shirtsOrdered * oShirts;
        double balance = total - amountPaid;
        boolean fullyPaid = amountPaid >= total;
        
        int percent = (int) (amountPaid / total * 100);
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirtsOrdered);
        System.out.printf("Packs of 5: %d%n", packsFive);
        System.out.printf("Loose Shirts: %d%n", looseShirt);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", amountPaid);    
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
        
    }
}