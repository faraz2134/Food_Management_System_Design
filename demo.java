import Users.Student;
import delivery.Delivery;
import food.Food;
import food.Menu;
import java.util.ArrayList;
import java.util.List;
import order.Order;
import order.OrderItems;
import order.OrderStatus;
public class demo {

public static void main(String[] args) {

    // Create food
    Food pizza = new Food(1, "Pizza", 120, true);
    Food burger = new Food(2, "Burger", 80, true);

    // Create menu
    Menu menu = new Menu();
    menu.addFoodItem(pizza);
    menu.addFoodItem(burger);

    // Display menu
    menu.displayMenu();

    // Create student
    Student student = new Student(1, "Akmal", "1234");
    Student student2 = new Student(2, "John", "5678");

    // Student chooses food
    OrderItems pizzaItem = new OrderItems(pizza, 2);
    OrderItems burgerItem = new OrderItems(burger, 1);
    OrderItems pizzaItem2 = new OrderItems(pizza, 1);
OrderItems burgerItem2 = new OrderItems(burger, 1);

List<OrderItems> items2 = new ArrayList<>();
items2.add(burgerItem2);

Order order2 = new Order(
    102,
    student2.getId(),
    items2,
    80,
    OrderStatus.PENDING
);

    // Put items into order
    List<OrderItems> items = new ArrayList<>();
    items.add(pizzaItem);
    items.add(burgerItem);
    items.add(pizzaItem2);

    // Create order
    Order order = new Order(
        101,
        student.getId(),
        items,
        320,
        OrderStatus.PENDING
    );

    // Student places order
    student.placeOrder(order);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Status: " + order.getStatus());
    student2.placeOrder(order2);
     System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + order2.getOrderId());
        System.out.println("Status: " + order2.getStatus());
        order2.displayOrder();
        Delivery delivery = new Delivery("123 Main St", "John Doe");
        delivery.deliverOrder(order2);
}

    
}