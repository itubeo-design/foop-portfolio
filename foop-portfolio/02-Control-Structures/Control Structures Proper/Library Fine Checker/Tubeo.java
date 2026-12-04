import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        
        char type = in.next().charAt(0);
        
        int overdue = in.nextInt();
        
        double ratePerDay;
        
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", overdue);
        
        double fine = overdue * ratePerDay;
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100){
            System.out.print("Borrowing: Suspended");
        } else {
            System.out.print("Borrowing: Allowed");
        }
    }
}