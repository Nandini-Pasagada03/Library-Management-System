public class Book {
    int id;
    String title;
    String author;
    boolean issued;
    int issuedTo; // Student Id

    Book(int id,String title,String author)
    {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued =false;
        this.issuedTo= 0; // nobody
    }
    String getStatus()
    {
        return issued ? "Issued to student " + issuedTo : "Available";
    }
}