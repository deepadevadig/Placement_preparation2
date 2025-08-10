public class magzine extends libraryitem {

    private int issuenumber;

    public magzine(int issuenumber,String author,String title,String id){
        super(author, title, id);
        this.issuenumber = issuenumber;

    }

    @Override
    public void  displayInfo(String name)
{
    super.displayInfo(name);
    System.out.println("issue date" + this.issuenumber);

}
    

    
}
