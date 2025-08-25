package bookstore;

import java.util.List;

public interface FindStrategy {
    public List<Book> findBook(String query, List<Book> books);
}
