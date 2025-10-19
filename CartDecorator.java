package cart.decorator;
import cart.CartCost;

public class CartDecorator implements CartCost {
    protected CartCost wrappee;
    protected String label;

    public CartDecorator(CartCost wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public String getDescription() {
        return wrappee.getDescription();
    }

    @Override
    public int getTotal() {
        return wrappee.getTotal();
    }
}
