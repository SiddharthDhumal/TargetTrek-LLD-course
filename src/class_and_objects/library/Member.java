package class_and_objects.library;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private static final int LIMIT = 2;

    private final String name;
    private final List<Book> held = new ArrayList<>();

    public Member(String name){
        this.name = name;
    }

    void borrow(Book book){
        if(!book.isAvailable()){
            System.out.println(name + ": " + book.getTitle() + " is out");
        }else if(held.size() >= LIMIT){
            System.out.println(name + ": limit of " + LIMIT + " reached");
        }else{
            book.goOut();
            held.add(book);
            System.out.println(name + " took " + book.getTitle());
        }

    }

    void giveBack(Book book){
        if(held.remove(book)){
            book.comeBack();
            System.out.println(name + " returned " + book.getTitle());
        }
    }


}
