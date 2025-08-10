// parent class
public class libraryitem{

    private String title;
    protected String author;
    public String id;

    public libraryitem(String Title,String Author, String Id){

        this.title = Title;
        this.author = Author;
        this.id = Id;


    }
     
    public void displayInfo(String name){

        System.out.println("Title=" + title);
        System.out.println("author=" + author);
        System.out.println("ID=" + id);
        


    }
    public void search(String Author)
    {
        
        System.out.println("Searching...using id.......=" );


    }
     public void search()
     {
         System.out.println("Inside protecte method Searching with nothing..........=" );
        


    }
     
    public static void main(String[] args) {
        
    }




}