public class Tubeo{
    public static void main(String[] args){
        String mountain = "Mount Apo";
        int heightMeters = 2954;
        double feet = 3.28084;
        double heightFeet = (double)heightMeters * feet;

        System.out.printf("Mountain: %s%nHeight: %d meters%nHeight in feet: %.2f", mountain, heightMeters, heightFeet);
    
    

    }
}