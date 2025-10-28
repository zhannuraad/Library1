package library;

public class EBook extends Book {
    double fileSizeMB;

    public EBook(String id, String title, String author, int year, double fileSizeMB) {
        super(id, title, author, year);
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String getType() {
        return "Электронная книга";
    }
}
