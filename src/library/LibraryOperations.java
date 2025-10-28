package library;

import java.util.List;

public interface LibraryOperations<T extends Book> {
    void addUser(User user);
    void addBook(String userId, T book);
    void removeBook(String userId, String bookId) throws BookNotFoundException;
    T findBook(String userId, String title) throws BookNotFoundException;
    List<T> getAllBooks();
}
