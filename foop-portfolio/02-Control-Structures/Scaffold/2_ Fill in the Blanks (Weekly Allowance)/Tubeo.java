import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        final int SCHOOL = 5;
        String name = in.nextLine();
        
        double weekly = in.nextDouble();
        double daily = weekly/SCHOOL;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance; P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);

    }
}