import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        double sBalance = in.nextDouble();
        
        int choice;
        double amount = 0;
        
        do {
            
            choice = in.nextInt();
            
            switch (choice) {
                case 1:
                    amount = in.nextDouble();
                    sBalance = sBalance + amount;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, sBalance);
                    break;
                case 2:
                    amount = in.nextDouble();
                    if (amount <= sBalance){
                        sBalance = sBalance - amount;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, sBalance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", sBalance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        
        System.out.printf("Final Balance: P%.2f%n", sBalance);
        
    }
}