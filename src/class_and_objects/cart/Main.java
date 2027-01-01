package class_and_objects.cart;

public class Main {
    public static void main(String[] args){
        Product pen = new Product();
        pen.name = "Pen";
        pen.price = 20;

        Product bag = new Product();
        bag.name = "Bag";
        bag.price = 900;

        Cart cart = new Cart();
        cart.addProduct(pen);
        cart.addProduct(pen);
        cart.addProduct(bag);

        System.out.println("total Items " + cart.itemCount());
        System.out.println("Total Rs : " + cart.getTotalPrice());
    }
}
