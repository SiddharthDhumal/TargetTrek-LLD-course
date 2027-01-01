package class_and_objects.library;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();

    void add(Book book){
        books.add(book);
    }

    Book find(String title){
        for(Book book:books){
            if(book.getTitle().equals(title)){
                return book;
            }
        }

        throw new IllegalArgumentException("Book not found with title " + title);
    }
}
