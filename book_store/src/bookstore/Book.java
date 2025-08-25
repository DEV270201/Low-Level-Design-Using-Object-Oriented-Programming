package bookstore;

import java.util.UUID;

public class Book {
    public String author;
    public String book_id;
    public String title;
    public String content;

    public Book(String author, String title, String content){
        this.author = author;
        this.title = title;
        this.content = content;
        this.book_id = UUID.randomUUID().toString();
    }

    public String getBookID(){
        return this.book_id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }

    //find word in the book
    public boolean findDirectWord(String word){
        String totalSearch = this.title + " " + this.author + " " + this.content;
        return totalSearch.toLowerCase().contains(word.toLowerCase());
    }
}
