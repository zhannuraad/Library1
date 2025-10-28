package library;

public class LibraryApp {
    public static void main(String[] args) {
        Library<Book> lib = new Library<>();

        for (int i = 1; i <= 5; i++) {
            lib.addUser(new Librarian("L" + i, "Библиотекарь" + i));
        }

        for (int i = 1; i <= 5; i++) {
            lib.addUser(new Reader("R" + i, "Читатель" + i));
        }

        for (int i = 1; i <= 5; i++) {
            lib.addBook("L1", new PrintedBook("P" + i, "Печатная" + i, "Автор" + i, 2000 + i, 100 + i));
        }

        for (int i = 1; i <= 5; i++) {
            lib.addBook("L2", new EBook("E" + i, "Электронная" + i, "Автор" + i, 2010 + i, 5.5 + i));
        }

        for (int i = 1; i <= 10; i++) {
            try {
                Book b = lib.findBook("R1", "Печатная" + i);
                System.out.println("Нашел: " + b);
            } catch (BookNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        try {
            throw new BookNotFoundException("Несуществующая");
        } catch (BookNotFoundException e) {
            System.out.println("Ошибка 1: " + e.getMessage());
        }

        try {
            throw new UserNotFoundException("Нет такого пользователя");
        } catch (UserNotFoundException e) {
            System.out.println("Ошибка 2: " + e.getMessage());
        }

        try {
            throw new AccessDeniedException("Доступ запрещён");
        } catch (AccessDeniedException e) {
            System.out.println("Ошибка 3: " + e.getMessage());
        }

        System.out.println("Программа завершена");
    }
}
