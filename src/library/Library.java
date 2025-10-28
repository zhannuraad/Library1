package library;

import java.util.*;

public class Library<T extends Book> implements LibraryOperations<T> {
    private Map<String, T> books = new HashMap<>();
    private Map<String, User> users = new HashMap<>();

    @Override
    public void addUser(User user) {
        users.put(user.id, user);
    }

    @Override
    public void addBook(String userId, T book) {
        books.put(book.id, book);
    }

    @Override
    public void removeBook(String userId, String bookId) throws BookNotFoundException {
        if (!books.containsKey(bookId)) {
            throw new BookNotFoundException("Книга не найдена: " + bookId);
        }
        books.remove(bookId);
    }

    @Override
    public T findBook(String userId, String title) throws BookNotFoundException {
        for (T b : books.values()) {
            if (b.title.equalsIgnoreCase(title)) {
                return b;
            }
        }
        throw new BookNotFoundException("Книга не найдена: " + title);
    }

    @Override
    public List<T> getAllBooks() {
        return new ArrayList<>(books.values());
    }
}
