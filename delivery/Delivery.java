package delivery;
import order.Order;
public class Delivery {
    private String deliveryAddress;
    private String deliveryBoyName;
    public Delivery(String deliveryAddress, String deliveryBoyName) {
        this.deliveryAddress = deliveryAddress;
        this.deliveryBoyName = deliveryBoyName;
    }public String getDeliveryAddress() {
        return deliveryAddress; 
    }public String getDeliveryBoyName() {
        return deliveryBoyName;
    }public void deliverOrder(Order order){
        System.out.println("Delivering order " + order.getOrderId() + " to " + deliveryAddress + " by " + deliveryBoyName);
    }

    

}