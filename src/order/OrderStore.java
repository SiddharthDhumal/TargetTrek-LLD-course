package order;

public class OrderStore {
    public void save(Order order,int total){
        System.out.println("Saved order of " + order.customer() + " for Rs " + total);
    }
}
