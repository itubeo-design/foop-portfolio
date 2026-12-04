import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner (System.in);
        
        int firstFloor = in.nextInt();
        int lastFloor = in.nextInt();
        int unitsperFloor = in.nextInt();
        
        int totalUnits = 0;
        for (int floor = firstFloor; floor <= lastFloor; floor++){
            if (floor == 13){
                continue; 
            }
            System.out.printf("Floor %d: ", floor);
            for (int unit = 1; unit <= unitsperFloor; unit++){
                System.out.print(" " + (floor * 100 + unit));
                totalUnits++;
            }
            System.out.println();
        }
        
        System.out.printf("%nTotal Units: %d", totalUnits);
    }
}