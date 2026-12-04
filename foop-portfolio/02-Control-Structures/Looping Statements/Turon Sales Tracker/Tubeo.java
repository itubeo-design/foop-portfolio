import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        final double TURON = 15.00;
        final int PIECES = 120;
        
        Scanner in = new Scanner(System.in);
        
        int schoolDays = in.nextInt();
        
        int total = 0;
        int out = 0;
        
        for (int day= 1; day <= schoolDays; day++){
            int sold = in.nextInt();
            System.out.printf("Day %d: %d pieces%n", day, sold);
            total+=sold; 
            if (sold >= PIECES){
                out++;
            }
        }
        
        double sales = TURON * (double)total;
        double ave = (double) total / schoolDays;
        
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-out Days: %d", total, sales, ave, out);

    }
}