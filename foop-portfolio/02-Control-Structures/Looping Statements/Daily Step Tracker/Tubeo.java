import java.util.Scanner; 

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        final int GOAL = 10000;
        
        int days = in.nextInt();
        
        int total = 0;
        int goalDays = 0;
        
        for (int day = 1; day <= days; day++){
            int steps = in.nextInt();
            System.out.printf("Day %d: %d steps%n", day, steps);
            total += steps;
            if (steps >= GOAL) {
                goalDays++;
            }
        
        if (day == days) {
            double ave = (double) total / days;
            System.out.printf("Total Steps: %d%nAverage Steps: %.2f%nDays Goal Reached: %d", total, ave, goalDays);
            in.close();
        }
        }
    }
}