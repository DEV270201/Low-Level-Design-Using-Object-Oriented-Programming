package bookstore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookStore {
    public Map<String, Book> books;
    public static BookStore instance;

    private BookStore(){
        this.books = new HashMap<>();
    }

    //get the instance of book store
    public static BookStore getInstance(){
        if(instance != null)
            return instance;
        return new BookStore();
    }

    //add new book
    public Book addNewBook(String author, String content, String title){
        Book book = new Book(author,title,content);
        books.put(book.getBookID(), book);
        System.out.println("Book: " + book.getTitle() + " added successfully");
        return book;
    }

    //remove book
    public boolean removeBook(String bookID){
        if(!books.containsKey(bookID)){
            System.out.println("No such book found!");
            return false;
        }
        Book book = books.remove(bookID);
        System.out.println("Book: " + book.getTitle() + " removed successfully");
        return true;
    }

    //search word
    public List<Book> findBooksContainingWord(String word){
        ArrayList<Book> foundBooks = new ArrayList<>();

        for(Book value: books.values()){
            if(value.findDirectWord(word)){
                foundBooks.add(value);
            }
        }
        
        return foundBooks;

    }

    //find by strategy
    public List<Book> findBooksByStrategy(String query, FindStrategy strategy){
        List<Book> booooks = new ArrayList<>(books.values());
        return strategy.findBook(query, booooks);
    }

}
