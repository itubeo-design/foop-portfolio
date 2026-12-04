public class Book extends CoopItem{
    private String author;
    
    public Book(String n, double p, String a){
        super(n, p);
        author = a;
    }
    
    public String getAuthor(){
        return author;
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Author: " + author);
    }
}