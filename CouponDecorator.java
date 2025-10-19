package cart.decorator;
import cart.CartCost;

public class CouponDecorator extends CartDecorator {
    private int discountPercent;

    public CouponDecorator(CartCost wrappee, int discountPercent) {
        super(wrappee);
        this.discountPercent = discountPercent;
        this.label = " - Coupon " + discountPercent + "%";
    }

    @Override
    public String getDescription() {
        return wrappee.getDescription() + label;
    }

    @Override
    public int getTotal() {
        int base = wrappee.getTotal();
        int discount = base * discountPercent / 100;
        return base - discount;
    }
}
