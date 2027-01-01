package class_and_objects;

public class SeatsDemo {
   public static void main(String[] args){
       Seat[] row = new Seat[3];
       System.out.println("before: " + row[0]);
       for(int i=0;i<row.length;i++){
           row[i] = new Seat(i+1);
       }

       row[1].booked = true;

       for(Seat seat:row){
           System.out.println("Seat " + seat.number + " " + (seat.booked ? "Booked" : "Free"));
       }
   }
}

class Seat{
    boolean booked;
    int number;

    Seat(int number){
        this.number = number;
    }
}
