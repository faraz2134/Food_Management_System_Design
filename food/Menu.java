package food;

import java.util.ArrayList;
import java.util.List;

public class Menu {

    private List<Food> foodItems;

    public Menu() {
        foodItems = new ArrayList<>();
    }

    public void addFoodItem(Food food) {
        foodItems.add(food);
    }

    public void displayMenu() {
        System.out.println("========== MENU ==========");

        for (Food food : foodItems) {
            if (food.isAvailable()) {
                System.out.println(
                    food.getId() + ". " +
                    food.getName() + " - ₹" +
                    food.getPrice()
                );
            }
        }

        System.out.println("==========================");
    }
}