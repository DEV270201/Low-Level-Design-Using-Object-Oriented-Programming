import bookstore.Book;
import bookstore.BookStore;
import bookstore.FindTitleStrategy;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BookStore book_store = BookStore.getInstance();
        Book book1 = book_store.addNewBook("JK Rowling", "good book", "Prisoner of Azkaban");
        Book book2 = book_store.addNewBook("JK Rowling", "good book another outstanding", "Deathly hollows 1");
        book_store.removeBook(book1.getBookID());
        List<Book> boooooks = book_store.findBooksContainingWord("gooD");
        boooooks = book_store.findBooksByStrategy("JK rowling", new FindTitleStrategy());
    }
}