package cart.decorator;
import cart.CartCost;

public class ShippingDecorator extends CartDecorator {
    private int shippingFee;

    public ShippingDecorator(CartCost wrappee, int shippingFee) {
        super(wrappee);
        this.shippingFee = shippingFee;
        this.label = " + Shipping";
    }

    @Override
    public String getDescription() {
        return wrappee.getDescription() + label;
    }

    @Override
    public int getTotal() {
        return wrappee.getTotal() + shippingFee;
    }
}
