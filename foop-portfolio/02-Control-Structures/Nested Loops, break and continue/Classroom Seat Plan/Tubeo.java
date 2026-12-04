import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        int rows = in.nextInt();
        int columns = in.nextInt();
        
        int seat = 1 ;
        
        for(int row = 1; row <= rows; row++){
            System.out.print("Row " + row +":");
            for (int col = 1; col <= columns; col++){
                System.out.printf("%4d", seat);
                seat++;
            }
            System.out.println();
        }
        System.out.println("Total Seats: " + (seat - 1));
    }
}