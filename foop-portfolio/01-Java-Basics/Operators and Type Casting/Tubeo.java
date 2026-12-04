public class Tubeo{
    public static void main(String[] args){
        int totalseconds = 4000;

        int totalminutes = totalseconds / 60;
        int hours = totalminutes / 60;
        int minutes = totalminutes % 60;
        int seconds = totalseconds % 60; 
        
        System.out.println(totalseconds + " seconds = " + hours + " hr " 
        + minutes + " min " + seconds + " sec " );
        
        int a = 85;
        int b = 90;
        int c = 78;
        
        double average = (double)(a + b + c)/3;
        
        boolean even = totalseconds % 2 == 0;
        
        System.out.println("Average of " + a + ", " + b + ", " + c + " " + "=" + " " + average);
        System.out.println("Is 4000 even? " + even);
        
    } 
}