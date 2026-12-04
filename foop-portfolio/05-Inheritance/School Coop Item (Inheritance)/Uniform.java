public class Uniform extends CoopItem {
    private String size;
    
    public Uniform(String n, double p, String s){
        super(n, p);
        setSize(s);
    }
    
    public String getSize(){
        return size;
    }
    
    public void setSize(String s){
        if(s.equals("S") || s.equals("M") || s.equals("L") || s.equals("XL")){
            size = s;
        } else {
            System.out.println("Invalid size: " + s + " Only S, M, L, or XL is allowed.");
        }
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Size: %s%n", size);
    }
}