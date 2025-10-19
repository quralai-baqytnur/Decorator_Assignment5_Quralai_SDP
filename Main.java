import cart.CartCost;
import cart.SimpleCart;
import cart.decorator.CouponDecorator;
import cart.decorator.ShippingDecorator;

public class Main {
    public static void main(String[] args) {
        SimpleCart cart = new SimpleCart();
        cart.setDescription("Shopping cart");
        cart.addItemPrice(5000);
        cart.addItemPrice(12000);
        CartCost cost = new CouponDecorator(cart, 10);
        cost = new ShippingDecorator(cost, 1500);

        System.out.println(cost.getDescription());
        System.out.println("Total: " + cost.getTotal());
    }
}
