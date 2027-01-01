package class_and_objects;

public class AnemicDemo {
    public static void main(String[] args){
        Elevator elevator = new Elevator();

        if(3>0 && 3<10){
            elevator.floor = 3;
        }
        elevator.floor = 99;
        System.out.println("floor: " + elevator.floor);

        SmartElevator smartElevator = new SmartElevator(10);
        smartElevator.goTo(3);
        smartElevator.goTo(99);
        System.out.println("Floor "+smartElevator.currentFloor());
    }
}

class Elevator{
    int floor;
}

class SmartElevator{
    private final int topFloor;
    private int floor;

    SmartElevator(int topFloor){
        this.topFloor = topFloor;
    }

    void goTo(int floor){
        if(floor<0 || floor>topFloor){
            System.out.println("Invalid Floor " + floor);
            return;
        }

        this.floor = floor;
    }

    int currentFloor(){
        return this.floor;
    }
}
