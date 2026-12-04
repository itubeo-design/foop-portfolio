import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        int grade = in.nextInt();
        
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        }
        else {
            System.out.println("Remarks: Failed");
        }    
        
    }
}