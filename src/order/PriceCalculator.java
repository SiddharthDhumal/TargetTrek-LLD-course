package order;

public class PriceCalculator {
    public int total(Order order){
        int total = order.price() * order.quantity();
        return order.coupon().equals("SAVE10") ? total - total*10/100 : total;
    }
}
