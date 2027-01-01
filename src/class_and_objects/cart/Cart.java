package class_and_objects.cart;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    List<Product> products = new ArrayList<>();

    void addProduct(Product product) {
        products.add(product);
    }

    int itemCount(){
        return products.size();
    }

    int getTotalPrice(){
        int sum = 0;
        for(Product product : products){
            sum += product.price;
        }
        return sum;
    }
}
