package order;

public class OrderService {
    private final OrderStore store;
    private final PriceCalculator prices;
    private final ReceiptMailer mailer;

    public OrderService(OrderStore store, PriceCalculator prices, ReceiptMailer mailer) {
        this.store = store;
        this.prices = prices;
        this.mailer = mailer;
    }

    public void place(Order order){
        int total = prices.total(order);
        store.save(order,total);
        mailer.send(order,total);
    }
}
