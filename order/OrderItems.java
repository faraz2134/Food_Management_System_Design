package order;
import food.Food;
public class OrderItems{
    private Food food;
    private int quantity;
    public OrderItems(Food food,int quantity){
        this.food=food;
        this.quantity=quantity;
    }public double getItemTotal() {
    return food.getPrice() * quantity;
}public Food getFood() {
    return food;
}public int getQuantity() {
    return quantity;
}
    public void displayOrderItems(){
        System.out.println(" Name: "+food.getName()+" Price: "+food.getPrice()+" Quantity: "+quantity);
    }
}