package order;

public class Main{
    public static void main(String[] args){
        OrderService orderService = new OrderService(
                new OrderStore(), new PriceCalculator(), new ReceiptMailer()
        );
        orderService.place(new Order("Asha", 2, 250, "SAVE10"));


        // pricing can be tried alone now: no database, no email
        System.out.println("Test: " + new PriceCalculator().total(new Order("X", 1, 100, "")));

    }
}