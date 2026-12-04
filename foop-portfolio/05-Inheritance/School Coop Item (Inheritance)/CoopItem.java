public class CoopItem{
    private String name;
    private double price;
    
    public CoopItem(String n, double p){
        name = n;
        price = p;
    }
    
    public String getName(){
        return name; 
    }
    
    public double getPrice(){
        return price; 
    }
    
    public void setPrice(double p){
        if(p > 0){
            price = p;
        }
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%nPrice: P%.2f%n", name, price);
    }
    
}