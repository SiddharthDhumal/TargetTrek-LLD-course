package class_and_objects;

public class CabDemo {
    public static void main(String[] args) {
        Cab first = new Cab();
        first.number = "KA-01-1111";

        Cab second = new Cab();
        second.number = "KA-01-2222";

        first.drive(12);
        first.drive(8);
        second.drive(5);

        first.describe();
        second.describe();
    }
}

class Cab {
    String number;      // state
    int kmDriven;

    void drive(int km) { // behaviour
        kmDriven = kmDriven + km;
    }

    void describe() {
        System.out.println(number + " has driven " + kmDriven + " km");
    }
}
