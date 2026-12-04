import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        double price = in.nextDouble();

        double saved = in.nextDouble();;
        double total = 0;
        int weeks = 0;
        
        for(int week= 1; total < price; week++){
            total = total + saved;
            System.out.printf("Week %d: P%.2f%n", week, total);
            weeks++;
        }
        
        double xtra = total - price; 
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f", name, weeks, xtra);
    }
}