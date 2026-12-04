import java.util.Scanner;

public class Tubeo {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        String name = in.nextLine();
        
        double weight = in.nextDouble();
        
        double heightCm = in.nextDouble();

        double heightM = heightCm / 100.0;
        
        double bmi = weight / (heightM * heightM);
        
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
                
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b", name, weight, heightM, bmi, normal);
    }
}