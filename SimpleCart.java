package cart;

public class SimpleCart implements CartCost {
    private String description;
    private int subtotal;

    public SimpleCart() {
        this.description = "Cart";
        this.subtotal = 0;
    }

    public void addItemPrice(int price) {
        subtotal += price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public int getTotal() {
        return subtotal;
    }
}
