package Users;

import order.Order;
import order.OrderStatus;

public class Admin extends User {

    public Admin(int id, String name, String password) {
        super(id, name, password);
    }

    public void acceptOrder(Order order) {
        order.updateStatus(OrderStatus.ACCEPTED);
    }
}