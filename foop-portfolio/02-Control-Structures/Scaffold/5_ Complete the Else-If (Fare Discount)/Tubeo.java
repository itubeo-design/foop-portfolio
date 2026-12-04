import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        final double DISCOUNT = 0.20;
        final double FARE = 13.00;
        
        char pass = in.next().charAt(0);
        
        double fare; 
        
        if (pass == 'S'){
            System.out.println("Passenger: Student");
            fare = FARE - (FARE * DISCOUNT);
        } else if (pass == 'C'){
            System.out.println("Passenger: Senior Citizen");
            fare = FARE - (FARE * DISCOUNT);
        } else if (pass == 'P'){
            System.out.println("Passenger: PWD");
            fare = FARE - (FARE * DISCOUNT);
        } else {
            System.out.println("Passenger: Regular");
            fare = FARE;
        }
        
        System.out.printf("Fare: P%.2f%n", fare);

    }
}