package library;

public class PrintedBook extends Book {
    int pages;

    public PrintedBook(String id, String title, String author, int year, int pages) {
        super(id, title, author, year);
        this.pages = pages;
    }

    @Override
    public String getType() {
        return "Печатная книга";
    }
}
