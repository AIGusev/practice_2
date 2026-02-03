package practice_2;

public class Book {

    String title;
    String author;

    public Book(String someTitle, String someAuthor){
        title = someTitle;
        author = someAuthor;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    void printInfo(){
        System.out.println("Название книги: " + getTitle());
        System.out.println("Автор книги:" + getAuthor());
    }
}
