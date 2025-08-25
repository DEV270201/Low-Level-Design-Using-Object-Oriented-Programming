package bookstore;

import java.util.ArrayList;
import java.util.List;

public class FindAuthorStrategy implements FindStrategy {
    @Override
    public List<Book> findBook(String query, List<Book> books){
        ArrayList<Book> books_list = new ArrayList<>();
        for(Book bk: books){
            if(bk.getAuthor().toLowerCase().equals(query.toLowerCase())){
                books_list.add(bk);
            }
        }

        return books_list;
    }
}
