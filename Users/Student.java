package Users;

import java.util.ArrayList;
import java.util.List;
import order.Order;

public class Student extends User {

    private List<Order> orders;

    public Student(int id, String name, String password) {
        super(id, name, password);
        this.orders = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }
    public int getId() {
        return super.getId();
    }
}