public class Ebook extends Book {
    
    private String fileformat;

    public Ebook(String author,String id, String title,String pageno,String fileformat)
    {
        super(id, title, author, 0);
        this.fileformat = fileformat;
    }
    public String getfileformat(){
        return fileformat;
    }

}
