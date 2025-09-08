package service;

import model.Food;

public class ShoppingCart {
    public Food[] cart;

    public ShoppingCart(Food[] cart) {
        this.cart = cart;
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (int i = 0; i < cart.length; i++) {
            total += cart[i].getPrice() * cart[i].getAmount();
        }
        return total;
    }

    public double getTotalPriceAfterDiscount() {
        double total = 0.0;
        for (int i = 0; i < cart.length; i++) {
            double discount = cart[i].getDiscount();
            double priceWithDiscount = cart[i].getPrice() * (1 - discount / 100.0);
            total += cart[i].getAmount() * priceWithDiscount;
        }
        return total;
    }

    public double getTotalPriceOfVegetarian() {
        double total = 0.0;
        for (int i = 0; i < cart.length; i++) {
            if (cart[i].isVegetarian()) {
                total += cart[i].getPrice() * cart[i].getAmount();
            }
        }
        return total;
    }
}