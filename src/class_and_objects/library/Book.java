package class_and_objects.library;

public class Book {
    private final String title;
    private boolean out;

    public Book(String title){
        this.title = title;
    }

    String getTitle(){
        return this.title;
    }

    boolean isAvailable(){
        return !this.out;
    }

    void goOut(){
        this.out = true;
    }

    void comeBack(){
        this.out  = false;
    }
}
