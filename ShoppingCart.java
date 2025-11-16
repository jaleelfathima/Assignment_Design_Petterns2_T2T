import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Item> items = new ArrayList<>();
    private PaymentStrategy paymentStrategy;

    public void addItem(Item item) {
        items.add(item);
        System.out.println("Added item "" + item.getName() + "" worth " + item.getPrice());
    }

    public int calculateTotal() {
        return items.stream().mapToInt(Item::getPrice).sum();
    }

    public void setPaymentStrategy(PaymentStrategy ps) {
        this.paymentStrategy = ps;
    }

    public void pay() {
        int total = calculateTotal();
        System.out.println("Total: " + total);
        if (paymentStrategy != null) paymentStrategy.pay(total);
        else System.out.println("No payment strategy selected!");
    }
}