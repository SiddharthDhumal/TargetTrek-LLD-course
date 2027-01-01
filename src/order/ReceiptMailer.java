package order;

public class ReceiptMailer {
    public void send(Order order,int total){
        System.out.println("Email: Dear " + order.customer() + ", you paid Rs " + total);
    }
}
