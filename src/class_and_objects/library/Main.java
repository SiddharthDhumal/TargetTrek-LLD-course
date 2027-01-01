package class_and_objects.library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.add(new Book("Java"));
        library.add(new Book("LLD"));
        library.add(new Book("SQL"));

        Member asha = new Member("asha");
        Member ravi  = new Member("ravi");

        asha.borrow(library.find("Java"));
        ravi.borrow(library.find("Java"));
        asha.borrow(library.find("LLD"));
        asha.borrow(library.find("SQL"));

        asha.giveBack(library.find("Java"));
        ravi.borrow(library.find("Java"));
    }

}
