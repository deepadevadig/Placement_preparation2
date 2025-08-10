public class Application {

    public static void main(String[] args) 
    {
        //parent class object
       // libraryitem item1 = new libraryitem("java book","Deepa","8756d");
        //item1.displayInfo(null);
        //item1.search();
        //item1.search("krishna");
        
        System.out.println("-----------------------------------");
        
 
        //child class object
        Book book1 = new Book("8784", "my book", "deepa devadig", 07);
        book1.displayInfo(null);
        book1.checkout();
        System.out.println("-----------------------------------");

        // creating another child class object
        magzine mag = new magzine(767,"mahesh arali sir", "The book", "785");
        mag.displayInfo(null);
        mag.checkout();
        System.out.println("-----------------------------------");

        //child class object
        Ebook newbook = new Ebook("sangam", "875", "this is my new book", "987", "xml");
        newbook.displayInfo(null);
        System.out.println("file format=" + newbook.getfileformat());
        System.out.println("-----------------------------------");

        
    }

    
}