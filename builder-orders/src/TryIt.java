import com.example.orders.*;
import java.util.List;

public class TryIt {
    public static void main(String[] args) {
        OrderLine l1 = new OrderLine("A", 1, 200);
        OrderLine l2 = new OrderLine("B", 3, 100);
        OrderService svc = new OrderService();
        Order o = svc.createOrder("o2", "a@b.com", List.of(l1, l2), 10, false, "demo order");
        System.out.println("Before: " + o.totalAfterDiscount());
        l1.setQuantity(999);
        System.out.println("After:  " + o.totalAfterDiscount());
        System.out.println("=> In the solution, totals remain stable due to defensive copies.");
    }
}
