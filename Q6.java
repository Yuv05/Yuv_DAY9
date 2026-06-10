import java.util.*;
interface FoodOrder {
    void placeOrder();
}

class Pizza implements FoodOrder {
    public void placeOrder() {
        System.out.println("Pizza Ordered");
    }
}

class Burger implements FoodOrder {
    public void placeOrder() {
        System.out.println("Burger Ordered");
    }
}

class Beverage implements FoodOrder {
    public void placeOrder() {
        System.out.println("Beverage Ordered");
    }
}

public class Q6 {
    public static void main(String[] args) {
        FoodOrder f = new Pizza();
        f.placeOrder();
    }
}