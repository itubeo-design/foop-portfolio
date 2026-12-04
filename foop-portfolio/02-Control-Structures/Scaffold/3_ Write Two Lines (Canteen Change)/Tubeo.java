import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        double price = in.nextDouble();
        int quantity = in.nextInt();
        double cash = in.nextDouble();
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f%n", total, cash, change);
        
    }
}