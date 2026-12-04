import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        
        int grade1 = in.nextInt();
        int grade2 = in.nextInt();
        int grade3 = in.nextInt();
        int grade4 = in.nextInt();
        
        double average = (double)(grade1 + grade2 + grade3 + grade4)/4;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        
        if (average >= 90){
            System.out.println("Descriptor: Outstanding");
        } else if (average >= 85){
            System.out.println("Descriptor: Very Satisfactory");
        } else if (average >= 80){
            System.out.println("Descriptor: Satisfactory");
        } else if (average >= 75){
            System.out.println("Descriptor: Fairly Satisfactory");
        } else {
            System.out.println("Descriptor: Did Not Meet Expectations");
        }
    
        boolean remarks = average >= 75;
        
        if (remarks){
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
        if (average >= 98){
            System.out.println("Honor: With Highest Honors");
        } else if (average >= 95){
            System.out.println("Honor: With High Honors");
        } else if (average >= 90){
            System.out.println("Honor: With Honors");
        } else {
            System.out.println("Honor: None");
        }
    }
}