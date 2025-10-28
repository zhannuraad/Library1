package library;

public abstract class Book {
    String id;
    String title;
    String author;
    int year;
    boolean available;

    public Book(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return title + " (" + author + ", " + year + ")";
    }
}
