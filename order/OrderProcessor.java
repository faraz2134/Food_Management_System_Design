package order;
public class OrderProcessor implements Runnable{
    private Order order;
    public OrderProcessor(Order order){
        this.order=order;
    }
    @Override
    public void run(){
      System.out.println("Processing order: " + order.getOrderId());
      System.out.println("Order status: " + order.getStatus());
    }

}