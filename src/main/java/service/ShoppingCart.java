package service;

import model.Apple;
import model.Discountable;
import model.Food;

public class ShoppingCart {
    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
}
    public double getTotalWithoutDiscount() {
        double sum = 0;

        for (Food food : foods) {
            sum += food.getAmount() * food.getPrice();
        }

        return sum;
    }

    public double getTotalWithDiscount() {
        double sum = 0;

        for (Food food : foods) {
            double total = food.getAmount() * food.getPrice();

            if (food instanceof Discountable) {
                double discount = ((Discountable) food).getDiscount();
                total = total - (total * discount / 100);
            }

            sum += total;
        }

        return sum;
    }

    public double getVegetarianTotalWithoutDiscount() {
        double sum = 0;

        for (Food food : foods) {
            if (food.isVegetarian()) {
                sum += food.getAmount() * food.getPrice();
            }
        }

        return sum;
    }
}
