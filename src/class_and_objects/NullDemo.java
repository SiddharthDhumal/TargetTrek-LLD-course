package class_and_objects;

public class NullDemo {
    public static void main(String[] args){
        Driver driver = null;
        try{
            System.out.println(driver.name);
        }catch(NullPointerException e){
            System.out.println("There is no driver yet");
        }
    }

}

class Driver{
    String name = "Ravi";
}
