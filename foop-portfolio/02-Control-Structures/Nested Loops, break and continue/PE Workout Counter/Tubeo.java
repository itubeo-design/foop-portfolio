import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        int sets = in.nextInt();
        int reps = in.nextInt();
        
        System.out.println("Exercise: " + name);
        
        int totalReps = 0;
        for (int set = 1; set <= sets; set++){
            System.out.print("Set: " + set);
            for(int rep = 1; rep <= reps; rep++){
                System.out.print(" " + rep);
                totalReps++;
            }
            System.out.println();
        }
        System.out.println("Total Reps: " + totalReps);
        
    }
}