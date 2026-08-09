package order;

import java.util.List;

public class Order {

    private int orderId;
    private int studentId;
    private List<OrderItems> orderItems;
    private double totalPrice;
    private OrderStatus status;

    public Order(
            int orderId,
            int studentId,
            List<OrderItems> orderItems,
            double totalPrice,
            OrderStatus status) {

        this.orderId = orderId;
        this.studentId = studentId;
        this.orderItems = orderItems;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getStudentId() {
        return studentId;
    }

    public List<OrderItems> getOrderItems() {
        return orderItems;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public synchronized void updateStatus(OrderStatus status) {
    this.status = status;
    System.out.println(
        "Order " + orderId + " -> " + status
    );
}public double calculateTotal() {
    double total = 0;

    for (OrderItems item : orderItems) {
        total += item.getItemTotal();
    }


    return total;
}public void displayOrder() {
    System.out.println("Order ID: " + orderId);

    for (OrderItems item : orderItems) {
        System.out.println(
            item.getFood().getName() +
            " x " + item.getQuantity() +
            " = $" + item.getItemTotal()
        );
    }

}
}