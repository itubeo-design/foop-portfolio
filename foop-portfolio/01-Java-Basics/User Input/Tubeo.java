import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print(" --- ---\n");
        
        System.out.print("Name: ");
        String name = input.nextLine();
        
        System.out.print("Written Work: ");
        double ww = input.nextDouble();
    
        System.out.print("Performance Task: ");
        double pt = input.nextDouble();
        
        final double WR = 0.20;
        final double PR = 0.50;
        final double ER = 0.30;
        
        double fg = (ww * WR) + (pt * PR);
        
        double exam = (75 - fg)/ER;
        
        double grade = (100 * ER) + fg;
        
        System.out.print("\n --- ---");

        System.out.printf("%nName: %s%nWritten Work: %.2f%nPerformance Task: %.2f%nGrade Before Exam: %.2f%nExam Score Needed: %.2f%nHighest Possible Grade: %.2f",
        name, ww, pt, fg, exam, grade);

        

        
        
    }
}