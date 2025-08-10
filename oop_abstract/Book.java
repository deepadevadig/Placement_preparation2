// child class
public class Book extends libraryitem
{
    private int pages;

public Book(String id,String title,String author,int pages)
{
    super(title, author, id);
    this.pages = pages;


}
@Override
public void  displayInfo(String name)
{
    super.displayInfo(name);
    System.out.println("display number of pages" + this.pages);
    

}
public void  checkout()
{
    System.out.println("hello i am a abstract method from book classs");
}
    
}
