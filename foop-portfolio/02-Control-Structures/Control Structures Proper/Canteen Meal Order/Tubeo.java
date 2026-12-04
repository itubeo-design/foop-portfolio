import java.util.Scanner;

public class Tubeo{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        int number = in.nextInt();
        
        int quantity = in.nextInt();
        
        String meal = "";
        double price;
        
        switch (number) {
            case 1:
                meal = "Chicken Adobo with Rice"; 
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
        }
        
        double total = price * (int)quantity;
        
        boolean valid = number >= 1 && number <= 4;
        
        if (valid){
            System.out.printf("Meal: %s%n", meal);
            System.out.printf("Price: P%.2f%n", price);
            System.out.printf("Quantity: %d%n", quantity);
            System.out.printf("Total: P%.2f%n", total);
        } else {
            System.out.print("Invalid meal number");
        }
    }
}