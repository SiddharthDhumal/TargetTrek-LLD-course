package class_and_objects;

public class ReferenceDemo {
    static void addBonus(Wallet wallet) {
        wallet.balance += 50;
    }

    public static void main(String[] args) {
        Wallet a = new Wallet();
        a.balance = 100;

        Wallet b = a;      // same object, second arrow
        b.balance = 500;
        System.out.println("a sees " + a.balance);

        addBonus(a);       // the method gets a copy of the arrow
        System.out.println("b sees " + b.balance);

        Wallet c = new Wallet();
        c.balance = 550;
        System.out.println("a == b: " + (a == b));
        System.out.println("a == c: " + (a == c));
    }
}

class Wallet {
    int balance;
}
