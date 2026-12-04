import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        double price = in.nextDouble();
        int stock = in.nextInt();
        double newPrice = in.nextDouble();
        
        CoopItem item = new CoopItem(name, price, stock);
        item.showInfo();
        
        item.setPrice(newPrice);
        System.out.println("After price update:");
        item.showInfo();
    }
}